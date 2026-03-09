package com.ergela.fighterservice.repository;

import com.ergela.fighterservice.model.Fighter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FighterRepository extends JpaRepository<Fighter, Long> {
    
    Optional<Fighter> findByNameIgnoreCase(String name);
    
    List<Fighter> findByStatus(String status);
    
    List<Fighter> findBySkillLevelGreaterThanEqual(Integer skillLevel);
    
    List<Fighter> findAllByOrderByTotalWinsDesc();
    
    List<Fighter> findByWeightClass(String weightClass);
}
