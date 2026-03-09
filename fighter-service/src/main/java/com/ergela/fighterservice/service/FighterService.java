package com.ergela.fighterservice.service;

import com.ergela.fighterservice.dto.FighterDTO;
import com.ergela.fighterservice.exception.FighterNotFoundException;
import com.ergela.fighterservice.model.Fighter;
import com.ergela.fighterservice.model.FighterStats;
import com.ergela.fighterservice.repository.FighterRepository;
import com.ergela.fighterservice.repository.FighterStatsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class FighterService {
    
    private final FighterRepository fighterRepository;
    private final FighterStatsRepository fighterStatsRepository;
    
    /**
     * Kreiraj novog borca
     */
    public FighterDTO createFighter(FighterDTO fighterDTO) {
        Fighter fighter = new Fighter();
        fighter.setName(fighterDTO.getName());
        fighter.setWeightClass(fighterDTO.getWeightClass());
        fighter.setBirthDate(fighterDTO.getBirthDate());
        fighter.setNationality(fighterDTO.getNationality());
        fighter.setExperienceYears(fighterDTO.getExperienceYears() != null ? fighterDTO.getExperienceYears() : 0);
        fighter.setSkillLevel(fighterDTO.getSkillLevel());
        fighter.setStatus("ACTIVE");
        
        Fighter savedFighter = fighterRepository.save(fighter);
        
        // Kreiraj inicijalne statistike
        FighterStats stats = new FighterStats();
        stats.setFighterId(savedFighter.getId());
        stats.setAverageFightDuration(0);
        stats.setKnockoutRatio(new BigDecimal("0"));
        stats.setWinRatio(new BigDecimal("0"));
        stats.setSubmissionWins(0);
        stats.setKnockoutWins(0);
        stats.setDecisionWins(0);
        fighterStatsRepository.save(stats);
        
        return convertToDTO(savedFighter);
    }
    
    /**
     * Pronađi borca po ID-u
     */
    public FighterDTO getFighterById(Long id) {
        Fighter fighter = fighterRepository.findById(id)
                .orElseThrow(() -> new FighterNotFoundException("Fighter not found with id: " + id));
        return convertToDTO(fighter);
    }
    
    /**
     * Pronađi borca po imenu
     */
    public FighterDTO getFighterByName(String name) {
        Fighter fighter = fighterRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new FighterNotFoundException("Fighter not found with name: " + name));
        return convertToDTO(fighter);
    }
    
    /**
     * Dobij sve borce
     */
    public List<FighterDTO> getAllFighters() {
        return fighterRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij borce određenog statusa
     */
    public List<FighterDTO> getFightersByStatus(String status) {
        return fighterRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij borce određene težine
     */
    public List<FighterDTO> getFightersByWeightClass(String weightClass) {
        return fighterRepository.findByWeightClass(weightClass).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij borce određenog nivoa veštine
     */
    public List<FighterDTO> getFightersBySkillLevel(Integer minSkillLevel) {
        return fighterRepository.findBySkillLevelGreaterThanEqual(minSkillLevel).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij najbolje borce (sortirano po pobedama)
     */
    public List<FighterDTO> getTopFighters(int limit) {
        return fighterRepository.findAllByOrderByTotalWinsDesc().stream()
                .limit(limit)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Ažuriraj borca
     */
    public FighterDTO updateFighter(Long id, FighterDTO fighterDTO) {
        Fighter fighter = fighterRepository.findById(id)
                .orElseThrow(() -> new FighterNotFoundException("Fighter not found with id: " + id));
        
        if (fighterDTO.getName() != null) fighter.setName(fighterDTO.getName());
        if (fighterDTO.getWeightClass() != null) fighter.setWeightClass(fighterDTO.getWeightClass());
        if (fighterDTO.getBirthDate() != null) fighter.setBirthDate(fighterDTO.getBirthDate());
        if (fighterDTO.getNationality() != null) fighter.setNationality(fighterDTO.getNationality());
        if (fighterDTO.getExperienceYears() != null) fighter.setExperienceYears(fighterDTO.getExperienceYears());
        if (fighterDTO.getSkillLevel() != null) fighter.setSkillLevel(fighterDTO.getSkillLevel());
        if (fighterDTO.getStatus() != null) fighter.setStatus(fighterDTO.getStatus());
        
        Fighter updatedFighter = fighterRepository.save(fighter);
        return convertToDTO(updatedFighter);
    }
    
    /**
     * Ažuriraj pobede/poraze borca
     */
    public void updateFighterRecord(Long fighterId, String result) {
        Fighter fighter = fighterRepository.findById(fighterId)
                .orElseThrow(() -> new FighterNotFoundException("Fighter not found with id: " + fighterId));
        
        if ("WIN".equals(result)) {
            fighter.setTotalWins(fighter.getTotalWins() + 1);
        } else if ("LOSS".equals(result)) {
            fighter.setTotalLosses(fighter.getTotalLosses() + 1);
        } else if ("DRAW".equals(result)) {
            fighter.setTotalDraws(fighter.getTotalDraws() + 1);
        }
        
        fighterRepository.save(fighter);
    }
    
    /**
     * Obriši borca
     */
    public void deleteFighter(Long id) {
        Fighter fighter = fighterRepository.findById(id)
                .orElseThrow(() -> new FighterNotFoundException("Fighter not found with id: " + id));
        fighterRepository.delete(fighter);
    }
    
    /**
     * Konvertuj Fighter entitet u DTO
     */
    private FighterDTO convertToDTO(Fighter fighter) {
        return new FighterDTO(
                fighter.getId(),
                fighter.getName(),
                fighter.getWeightClass(),
                fighter.getBirthDate(),
                fighter.getNationality(),
                fighter.getExperienceYears(),
                fighter.getSkillLevel(),
                fighter.getTotalWins(),
                fighter.getTotalLosses(),
                fighter.getTotalDraws(),
                fighter.getStatus()
        );
    }
}
