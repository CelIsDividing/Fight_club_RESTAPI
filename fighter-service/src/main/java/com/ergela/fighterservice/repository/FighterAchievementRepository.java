package com.ergela.fighterservice.repository;

import com.ergela.fighterservice.model.FighterAchievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FighterAchievementRepository extends JpaRepository<FighterAchievement, Long> {
    
    List<FighterAchievement> findByFighterId(Long fighterId);
}
