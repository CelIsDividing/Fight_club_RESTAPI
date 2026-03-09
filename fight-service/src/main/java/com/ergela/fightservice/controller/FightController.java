package com.ergela.fightservice.controller;

import com.ergela.fightservice.dto.FightDTO;
import com.ergela.fightservice.model.FightHistory;
import com.ergela.fightservice.service.FightService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fights")
@AllArgsConstructor
public class FightController {
    
    private final FightService fightService;
    
    /**
     * POST - Rasporedi novi mečko
     */
    @PostMapping("/schedule")
    public ResponseEntity<FightDTO> scheduleFight(
            @RequestParam Long fighter1Id,
            @RequestParam Long fighter2Id,
            @RequestParam(defaultValue = "EXHIBITION") String fightType) {
        FightDTO scheduledFight = fightService.scheduleFight(fighter1Id, fighter2Id, fightType);
        return new ResponseEntity<>(scheduledFight, HttpStatus.CREATED);
    }
    
    /**
     * GET - Pronađi mečko po ID-u
     */
    @GetMapping("/{id}")
    public ResponseEntity<FightDTO> getFightById(@PathVariable Long id) {
        FightDTO fight = fightService.getFightById(id);
        return new ResponseEntity<>(fight, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij sve mečkove
     */
    @GetMapping
    public ResponseEntity<List<FightDTO>> getAllFights() {
        List<FightDTO> fights = fightService.getAllFights();
        return new ResponseEntity<>(fights, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij mečkove određenog statusa
     */
    @GetMapping("/search/by-status")
    public ResponseEntity<List<FightDTO>> getFightsByStatus(@RequestParam String status) {
        List<FightDTO> fights = fightService.getFightsByStatus(status);
        return new ResponseEntity<>(fights, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij mečkove određenog borca
     */
    @GetMapping("/fighter/{fighterId}")
    public ResponseEntity<List<FightDTO>> getFighterFights(@PathVariable Long fighterId) {
        List<FightDTO> fights = fightService.getFighterFights(fighterId);
        return new ResponseEntity<>(fights, HttpStatus.OK);
    }
    
    /**
     * POST - Simuliraj mečko i generiši rezultat
     * Ovo je kompleksna operacija koja koristi probabilistički proračun
     */
    @PostMapping("/{id}/simulate")
    public ResponseEntity<FightDTO> simulateFight(@PathVariable Long id) {
        FightDTO simulatedFight = fightService.simulateFight(id);
        return new ResponseEntity<>(simulatedFight, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij istoriju mečka
     */
    @GetMapping("/{id}/history")
    public ResponseEntity<List<FightHistory>> getFightHistory(@PathVariable Long id) {
        List<FightHistory> history = fightService.getFightHistory(id);
        return new ResponseEntity<>(history, HttpStatus.OK);
    }
    
    /**
     * DELETE - Obriši mečko
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFight(@PathVariable Long id) {
        fightService.deleteFight(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
