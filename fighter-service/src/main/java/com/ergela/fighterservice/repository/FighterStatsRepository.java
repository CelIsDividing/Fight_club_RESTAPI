package com.ergela.fighterservice.repository;

import com.ergela.fighterservice.model.FighterStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FighterStatsRepository extends JpaRepository<FighterStats, Long> {
    
    Optional<FighterStats> findByFighterId(Long fighterId);
}
