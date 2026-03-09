package com.ergela.tournamentservice.controller;

import com.ergela.tournamentservice.dto.TournamentDTO;
import com.ergela.tournamentservice.model.TournamentBracket;
import com.ergela.tournamentservice.model.TournamentParticipant;
import com.ergela.tournamentservice.service.TournamentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
@AllArgsConstructor
public class TournamentController {
    
    private final TournamentService tournamentService;
    
    /**
     * POST - Kreiraj novi turnir
     */
    @PostMapping
    public ResponseEntity<TournamentDTO> createTournament(@Valid @RequestBody TournamentDTO dto) {
        TournamentDTO created = tournamentService.createTournament(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    /**
     * GET - Pronađi turnir po ID-u
     */
    @GetMapping("/{id}")
    public ResponseEntity<TournamentDTO> getTournamentById(@PathVariable Long id) {
        TournamentDTO tournament = tournamentService.getTournamentById(id);
        return new ResponseEntity<>(tournament, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij sve turnire
     */
    @GetMapping
    public ResponseEntity<List<TournamentDTO>> getAllTournaments() {
        List<TournamentDTO> tournaments = tournamentService.getAllTournaments();
        return new ResponseEntity<>(tournaments, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij turnire određenog statusa
     */
    @GetMapping("/search/by-status")
    public ResponseEntity<List<TournamentDTO>> getTournamentsByStatus(@RequestParam String status) {
        List<TournamentDTO> tournaments = tournamentService.getTournamentsByStatus(status);
        return new ResponseEntity<>(tournaments, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij turnire određenog tipa
     */
    @GetMapping("/search/by-type")
    public ResponseEntity<List<TournamentDTO>> getTournamentsByType(@RequestParam String type) {
        List<TournamentDTO> tournaments = tournamentService.getTournamentsByType(type);
        return new ResponseEntity<>(tournaments, HttpStatus.OK);
    }
    
    /**
     * PUT - Ažuriraj turnir
     */
    @PutMapping("/{id}")
    public ResponseEntity<TournamentDTO> updateTournament(@PathVariable Long id, @Valid @RequestBody TournamentDTO dto) {
        TournamentDTO updated = tournamentService.updateTournament(id, dto);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    /**
     * POST - Dodaj učesnika u turnir
     */
    @PostMapping("/{tournamentId}/participants/{fighterId}")
    public ResponseEntity<Void> addParticipant(@PathVariable Long tournamentId, @PathVariable Long fighterId) {
        tournamentService.addParticipant(tournamentId, fighterId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    
    /**
     * GET - Dobij učesnike turnira
     */
    @GetMapping("/{tournamentId}/participants")
    public ResponseEntity<List<TournamentParticipant>> getTournamentParticipants(@PathVariable Long tournamentId) {
        List<TournamentParticipant> participants = tournamentService.getTournamentParticipants(tournamentId);
        return new ResponseEntity<>(participants, HttpStatus.OK);
    }
    
    /**
     * POST - Generiši bracket za turnir
     */
    @PostMapping("/{tournamentId}/generate-bracket")
    public ResponseEntity<Void> generateBracket(@PathVariable Long tournamentId) {
        tournamentService.generateBracket(tournamentId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    
    /**
     * GET - Dobij bracket za turnir
     */
    @GetMapping("/{tournamentId}/bracket")
    public ResponseEntity<List<TournamentBracket>> getTournamentBracket(@PathVariable Long tournamentId) {
        List<TournamentBracket> bracket = tournamentService.getTournamentBracket(tournamentId);
        return new ResponseEntity<>(bracket, HttpStatus.OK);
    }
    
    /**
     * DELETE - Obriši turnir
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTournament(@PathVariable Long id) {
        tournamentService.deleteTournament(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
