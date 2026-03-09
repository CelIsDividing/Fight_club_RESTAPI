package com.ergela.fighterservice.controller;

import com.ergela.fighterservice.dto.FighterDTO;
import com.ergela.fighterservice.service.FighterService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fighters")
@AllArgsConstructor
public class FighterController {
    
    private final FighterService fighterService;
    
    /**
     * POST - Kreiraj novog borca
     */
    @PostMapping
    public ResponseEntity<FighterDTO> createFighter(@Valid @RequestBody FighterDTO fighterDTO) {
        FighterDTO createdFighter = fighterService.createFighter(fighterDTO);
        return new ResponseEntity<>(createdFighter, HttpStatus.CREATED);
    }
    
    /**
     * GET - Pronađi borca po ID-u
     */
    @GetMapping("/{id}")
    public ResponseEntity<FighterDTO> getFighterById(@PathVariable Long id) {
        FighterDTO fighter = fighterService.getFighterById(id);
        return new ResponseEntity<>(fighter, HttpStatus.OK);
    }
    
    /**
     * GET - Pronađi borca po imenu
     */
    @GetMapping("/search/by-name")
    public ResponseEntity<FighterDTO> getFighterByName(@RequestParam String name) {
        FighterDTO fighter = fighterService.getFighterByName(name);
        return new ResponseEntity<>(fighter, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij sve borce
     */
    @GetMapping
    public ResponseEntity<List<FighterDTO>> getAllFighters() {
        List<FighterDTO> fighters = fighterService.getAllFighters();
        return new ResponseEntity<>(fighters, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij borce određenog statusa
     */
    @GetMapping("/search/by-status")
    public ResponseEntity<List<FighterDTO>> getFightersByStatus(@RequestParam String status) {
        List<FighterDTO> fighters = fighterService.getFightersByStatus(status);
        return new ResponseEntity<>(fighters, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij borce određene težine
     */
    @GetMapping("/search/by-weight-class")
    public ResponseEntity<List<FighterDTO>> getFightersByWeightClass(@RequestParam String weightClass) {
        List<FighterDTO> fighters = fighterService.getFightersByWeightClass(weightClass);
        return new ResponseEntity<>(fighters, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij borce određenog nivoa veštine
     */
    @GetMapping("/search/by-skill-level")
    public ResponseEntity<List<FighterDTO>> getFightersBySkillLevel(@RequestParam Integer minSkillLevel) {
        List<FighterDTO> fighters = fighterService.getFightersBySkillLevel(minSkillLevel);
        return new ResponseEntity<>(fighters, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij najbolje borce
     */
    @GetMapping("/top-fighters")
    public ResponseEntity<List<FighterDTO>> getTopFighters(@RequestParam(defaultValue = "10") int limit) {
        List<FighterDTO> fighters = fighterService.getTopFighters(limit);
        return new ResponseEntity<>(fighters, HttpStatus.OK);
    }
    
    /**
     * PUT - Ažuriraj borca
     */
    @PutMapping("/{id}")
    public ResponseEntity<FighterDTO> updateFighter(@PathVariable Long id, @Valid @RequestBody FighterDTO fighterDTO) {
        FighterDTO updatedFighter = fighterService.updateFighter(id, fighterDTO);
        return new ResponseEntity<>(updatedFighter, HttpStatus.OK);
    }
    
    /**
     * PATCH - Ažuriraj pobede/poraze borca
     */
    @PatchMapping("/{id}/record")
    public ResponseEntity<Void> updateFighterRecord(@PathVariable Long id, @RequestParam String result) {
        fighterService.updateFighterRecord(id, result);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    /**
     * DELETE - Obriši borca
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFighter(@PathVariable Long id) {
        fighterService.deleteFighter(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
