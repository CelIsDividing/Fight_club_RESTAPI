package com.ergela.statisticsservice.repository;

import com.ergela.statisticsservice.model.Leaderboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    
    Optional<Leaderboard> findByFighterId(Long fighterId);
    
    List<Leaderboard> findAllByOrderByPositionAsc();
    
    List<Leaderboard> findByWeightClass(String weightClass);
}
