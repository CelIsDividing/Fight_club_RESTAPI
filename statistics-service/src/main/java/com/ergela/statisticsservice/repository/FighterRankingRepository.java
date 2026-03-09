package com.ergela.statisticsservice.repository;

import com.ergela.statisticsservice.model.FighterRanking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FighterRankingRepository extends JpaRepository<FighterRanking, Long> {
    
    Optional<FighterRanking> findByFighterId(Long fighterId);
    
    List<FighterRanking> findAllByOrderByRankAsc();
    
    List<FighterRanking> findTop10ByOrderByRankAsc();
}
