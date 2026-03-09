package com.ergela.tournamentservice.service;

import com.ergela.tournamentservice.client.FightServiceClient;
import com.ergela.tournamentservice.dto.TournamentDTO;
import com.ergela.tournamentservice.exception.TournamentNotFoundException;
import com.ergela.tournamentservice.model.Tournament;
import com.ergela.tournamentservice.model.TournamentBracket;
import com.ergela.tournamentservice.model.TournamentParticipant;
import com.ergela.tournamentservice.repository.TournamentBracketRepository;
import com.ergela.tournamentservice.repository.TournamentParticipantRepository;
import com.ergela.tournamentservice.repository.TournamentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class TournamentService {
    
    private final TournamentRepository tournamentRepository;
    private final TournamentParticipantRepository participantRepository;
    private final TournamentBracketRepository bracketRepository;
    private final FightServiceClient fightServiceClient;
    
    /**
     * Kreiraj novi turnir
     */
    public TournamentDTO createTournament(TournamentDTO dto) {
        Tournament tournament = new Tournament();
        tournament.setName(dto.getName());
        tournament.setDescription(dto.getDescription());
        tournament.setStartDate(dto.getStartDate());
        tournament.setEndDate(dto.getEndDate());
        tournament.setTournamentType(dto.getTournamentType() != null ? dto.getTournamentType() : "KNOCKOUT");
        tournament.setMaxParticipants(dto.getMaxParticipants());
        tournament.setStatus("PLANNING");
        
        Tournament saved = tournamentRepository.save(tournament);
        return convertToDTO(saved);
    }
    
    /**
     * Pronađi turnir po ID-u
     */
    public TournamentDTO getTournamentById(Long id) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + id));
        return convertToDTO(tournament);
    }
    
    /**
     * Dobij sve turnire
     */
    public List<TournamentDTO> getAllTournaments() {
        return tournamentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij turnire određenog statusa
     */
    public List<TournamentDTO> getTournamentsByStatus(String status) {
        return tournamentRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij turnire određenog tipa
     */
    public List<TournamentDTO> getTournamentsByType(String type) {
        return tournamentRepository.findByTournamentType(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Ažuriraj turnir
     */
    public TournamentDTO updateTournament(Long id, TournamentDTO dto) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + id));
        
        if (dto.getName() != null) tournament.setName(dto.getName());
        if (dto.getDescription() != null) tournament.setDescription(dto.getDescription());
        if (dto.getStatus() != null) tournament.setStatus(dto.getStatus());
        
        Tournament updated = tournamentRepository.save(tournament);
        return convertToDTO(updated);
    }
    
    /**
     * Dodaj učesnika u turnir
     */
    public void addParticipant(Long tournamentId, Long fighterId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + tournamentId));
        
        if (tournament.getTotalParticipants() >= tournament.getMaxParticipants()) {
            throw new IllegalArgumentException("Tournament is full");
        }
        
        // Proveri da li je već učesnik
        if (participantRepository.findByTournamentIdAndFighterId(tournamentId, fighterId).isPresent()) {
            throw new IllegalArgumentException("Fighter is already a participant");
        }
        
        TournamentParticipant participant = new TournamentParticipant();
        participant.setTournamentId(tournamentId);
        participant.setFighterId(fighterId);
        participant.setSeed(tournament.getTotalParticipants() + 1);
        participant.setStatus("ACTIVE");
        
        participantRepository.save(participant);
        
        // Ažuriraj broj učesnika
        tournament.setTotalParticipants(tournament.getTotalParticipants() + 1);
        tournamentRepository.save(tournament);
    }
    
    /**
     * Generiši bracket za turnir - KNOCKOUT sistem
     */
    public void generateBracket(Long tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + tournamentId));
        
        if (!"PLANNING".equals(tournament.getStatus())) {
            throw new IllegalArgumentException("Bracket can only be generated for PLANNING tournaments");
        }
        
        List<TournamentParticipant> participants = participantRepository.findByTournamentId(tournamentId);
        
        if (participants.size() < 2) {
            throw new IllegalArgumentException("Tournament must have at least 2 participants");
        }
        
        // Clear existing brackets
        List<TournamentBracket> existingBrackets = bracketRepository.findByTournamentId(tournamentId);
        bracketRepository.deleteAll(existingBrackets);
        
        // Generiši first round
        int roundNumber = 1;
        int matchNumber = 1;
        
        for (int i = 0; i < participants.size(); i += 2) {
            TournamentBracket bracket = new TournamentBracket();
            bracket.setTournamentId(tournamentId);
            bracket.setRoundNumber(roundNumber);
            bracket.setMatchNumber(matchNumber);
            bracket.setFighter1Id(participants.get(i).getFighterId());
            
            if (i + 1 < participants.size()) {
                bracket.setFighter2Id(participants.get(i + 1).getFighterId());
            }
            
            bracket.setStatus("PENDING");
            bracketRepository.save(bracket);
            matchNumber++;
        }
        
        tournament.setStatus("ONGOING");
        tournamentRepository.save(tournament);
    }
    
    /**
     * Dobij bracket za turnir
     */
    public List<TournamentBracket> getTournamentBracket(Long tournamentId) {
        return bracketRepository.findByTournamentId(tournamentId);
    }
    
    /**
     * Dobij učesnike turnira
     */
    public List<TournamentParticipant> getTournamentParticipants(Long tournamentId) {
        return participantRepository.findByTournamentId(tournamentId);
    }
    
    /**
     * Obriši turnir
     */
    public void deleteTournament(Long id) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + id));
        tournamentRepository.delete(tournament);
    }
    
    /**
     * Konvertuj Tournament u DTO
     */
    private TournamentDTO convertToDTO(Tournament tournament) {
        return new TournamentDTO(
                tournament.getId(),
                tournament.getName(),
                tournament.getDescription(),
                tournament.getStartDate(),
                tournament.getEndDate(),
                tournament.getTournamentType(),
                tournament.getStatus(),
                tournament.getMaxParticipants(),
                tournament.getTotalParticipants(),
                tournament.getWinnerId()
        );
    }
}
