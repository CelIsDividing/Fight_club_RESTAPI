package com.ergela.statisticsservice.repository;

import com.ergela.statisticsservice.model.SeasonStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeasonStatisticsRepository extends JpaRepository<SeasonStatistics, Long> {
    
    Optional<SeasonStatistics> findBySeasonYearAndFighterId(Integer seasonYear, Long fighterId);
    
    List<SeasonStatistics> findBySeasonYear(Integer seasonYear);
    
    List<SeasonStatistics> findByFighterId(Long fighterId);
}
