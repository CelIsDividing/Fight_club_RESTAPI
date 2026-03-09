package com.ergela.fightservice.service;

import com.ergela.fightservice.client.FighterServiceClient;
import com.ergela.fightservice.dto.FightDTO;
import com.ergela.fightservice.dto.FighterInfoDTO;
import com.ergela.fightservice.exception.FightNotFoundException;
import com.ergela.fightservice.model.Fight;
import com.ergela.fightservice.model.FightHistory;
import com.ergela.fightservice.repository.FightHistoryRepository;
import com.ergela.fightservice.repository.FightRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class FightService {
    
    private final FightRepository fightRepository;
    private final FightHistoryRepository fightHistoryRepository;
    private final FighterServiceClient fighterServiceClient;
    private final Random random = new Random();
    
    /**
     * Kreiraj novi mečko sa probabilističkim proračunom šansi
     */
    public FightDTO scheduleFight(Long fighter1Id, Long fighter2Id, String fightType) {
        // Preuzmi podatke o borcima
        FighterInfoDTO fighter1 = fighterServiceClient.getFighterById(fighter1Id);
        FighterInfoDTO fighter2 = fighterServiceClient.getFighterById(fighter2Id);
        
        if (fighter1 == null || fighter2 == null) {
            throw new IllegalArgumentException("One or both fighters not found");
        }
        
        // Kreiraj fight entitet
        Fight fight = new Fight();
        fight.setFighter1Id(fighter1Id);
        fight.setFighter2Id(fighter2Id);
        fight.setStatus("PENDING");
        fight.setFightType(fightType);
        fight.setScheduledDate(LocalDateTime.now().plusDays(7));
        fight.setRounds(3);
        
        Fight savedFight = fightRepository.save(fight);
        
        // Izračunaj šanse pobede
        FightDTO result = convertToDTO(savedFight);
        calculateWinProbabilities(fighter1, fighter2, result);
        
        return result;
    }
    
    /**
     * Izračunaj šanse pobede za oba borca
     * Kompleksna logika: uzima u obzir nivo veštine, iskustvo, pobede, poraze
     */
    private void calculateWinProbabilities(FighterInfoDTO fighter1, FighterInfoDTO fighter2, FightDTO result) {
        // Osnovna šansa = nivo veštine (0-10)
        double fighter1BaseChance = fighter1.getSkillLevel() != null ? fighter1.getSkillLevel() : 5;
        double fighter2BaseChance = fighter2.getSkillLevel() != null ? fighter2.getSkillLevel() : 5;
        
        // Bonus za iskustvo (do 2 boda)
        double fighter1ExperienceBonus = (fighter1.getExperienceYears() != null ? fighter1.getExperienceYears() : 0) * 0.1;
        double fighter2ExperienceBonus = (fighter2.getExperienceYears() != null ? fighter2.getExperienceYears() : 0) * 0.1;
        fighter1ExperienceBonus = Math.min(fighter1ExperienceBonus, 2);
        fighter2ExperienceBonus = Math.min(fighter2ExperienceBonus, 2);
        
        // Bonus/malus za win-loss ratio
        int fighter1Wins = fighter1.getTotalWins() != null ? fighter1.getTotalWins() : 0;
        int fighter1Losses = fighter1.getTotalLosses() != null ? fighter1.getTotalLosses() : 0;
        int fighter2Wins = fighter2.getTotalWins() != null ? fighter2.getTotalWins() : 0;
        int fighter2Losses = fighter2.getTotalLosses() != null ? fighter2.getTotalLosses() : 0;
        
        double fighter1WinRatio = fighter1Losses == 0 ? 
                (fighter1Wins == 0 ? 0.5 : 1.0) : 
                (double) fighter1Wins / (fighter1Wins + fighter1Losses);
        
        double fighter2WinRatio = fighter2Losses == 0 ? 
                (fighter2Wins == 0 ? 0.5 : 1.0) : 
                (double) fighter2Wins / (fighter2Wins + fighter2Losses);
        
        // Ukupne šanse (normalizovane na 0-100%)
        double fighter1TotalChance = fighter1BaseChance + fighter1ExperienceBonus + (fighter1WinRatio * 2);
        double fighter2TotalChance = fighter2BaseChance + fighter2ExperienceBonus + (fighter2WinRatio * 2);
        
        double totalChance = fighter1TotalChance + fighter2TotalChance;
        double fighter1Probability = (fighter1TotalChance / totalChance) * 100;
        double fighter2Probability = (fighter2TotalChance / totalChance) * 100;
        
        result.setFighter1WinProbability(Math.round(fighter1Probability * 100.0) / 100.0);
        result.setFighter2WinProbability(Math.round(fighter2Probability * 100.0) / 100.0);
    }
    
    /**
     * Pronađi mečko po ID-u
     */
    public FightDTO getFightById(Long id) {
        Fight fight = fightRepository.findById(id)
                .orElseThrow(() -> new FightNotFoundException("Fight not found with id: " + id));
        FightDTO dto = convertToDTO(fight);
        
        // Ako je mečko završen, ne računaj šanse
        if (!"FINISHED".equals(fight.getStatus())) {
            FighterInfoDTO fighter1 = fighterServiceClient.getFighterById(fight.getFighter1Id());
            FighterInfoDTO fighter2 = fighterServiceClient.getFighterById(fight.getFighter2Id());
            calculateWinProbabilities(fighter1, fighter2, dto);
        }
        
        return dto;
    }
    
    /**
     * Dobij sve mečkove
     */
    public List<FightDTO> getAllFights() {
        return fightRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij mečkove određenog statusa
     */
    public List<FightDTO> getFightsByStatus(String status) {
        return fightRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij mečkove određenog borca
     */
    public List<FightDTO> getFighterFights(Long fighterId) {
        return fightRepository.findByFighter1IdOrFighter2Id(fighterId, fighterId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Simuliraj mečko i izračunaj rezultat
     */
    public FightDTO simulateFight(Long fightId) {
        Fight fight = fightRepository.findById(fightId)
                .orElseThrow(() -> new FightNotFoundException("Fight not found with id: " + fightId));
        
        if (!"PENDING".equals(fight.getStatus())) {
            throw new IllegalArgumentException("Only PENDING fights can be simulated");
        }
        
        // Preuzmi podatke o borcima
        FighterInfoDTO fighter1 = fighterServiceClient.getFighterById(fight.getFighter1Id());
        FighterInfoDTO fighter2 = fighterServiceClient.getFighterById(fight.getFighter2Id());
        
        // Izračunaj šance
        FightDTO tempDTO = new FightDTO();
        calculateWinProbabilities(fighter1, fighter2, tempDTO);
        
        // Simuliraj rezultat na osnovu šansi
        double randomValue = random.nextDouble() * 100;
        Long winnerId;
        String resultType;
        
        if (randomValue < tempDTO.getFighter1WinProbability()) {
            winnerId = fight.getFighter1Id();
            resultType = generateResultType(); // KO, SUBMISSION, DECISION
        } else {
            winnerId = fight.getFighter2Id();
            resultType = generateResultType();
        }
        
        // Ažuriraj fight
        fight.setStatus("FINISHED");
        fight.setWinnerId(winnerId);
        fight.setResultType(resultType);
        fight.setStartDate(LocalDateTime.now());
        fight.setEndDate(LocalDateTime.now());
        fight.setDurationMinutes(random.nextInt(25) + 5); // 5-30 minuta
        
        Fight updatedFight = fightRepository.save(fight);
        
        // Kreiraj fight history event
        FightHistory historyEvent = new FightHistory();
        historyEvent.setFightId(fightId);
        historyEvent.setFighterId(winnerId);
        historyEvent.setEventType("FIGHT_END");
        historyEvent.setEventTimestamp(LocalDateTime.now());
        historyEvent.setEventDescription("Fighter " + winnerId + " won by " + resultType);
        fightHistoryRepository.save(historyEvent);
        
        return convertToDTO(updatedFight);
    }
    
    /**
     * Generiši random tip rezultata
     */
    private String generateResultType() {
        String[] resultTypes = {"KO", "SUBMISSION", "DECISION"};
        return resultTypes[random.nextInt(resultTypes.length)];
    }
    
    /**
     * Dobij istoriju mečka
     */
    public List<FightHistory> getFightHistory(Long fightId) {
        return fightHistoryRepository.findByFightId(fightId);
    }
    
    /**
     * Obriši mečko
     */
    public void deleteFight(Long id) {
        Fight fight = fightRepository.findById(id)
                .orElseThrow(() -> new FightNotFoundException("Fight not found with id: " + id));
        fightRepository.delete(fight);
    }
    
    /**
     * Konvertuj Fight entitet u DTO
     */
    private FightDTO convertToDTO(Fight fight) {
        return new FightDTO(
                fight.getId(),
                fight.getFighter1Id(),
                fight.getFighter2Id(),
                fight.getWinnerId(),
                fight.getStatus(),
                fight.getFightType(),
                fight.getScheduledDate(),
                fight.getStartDate(),
                fight.getEndDate(),
                fight.getDurationMinutes(),
                fight.getRounds(),
                fight.getResultType(),
                null, null
        );
    }
}
