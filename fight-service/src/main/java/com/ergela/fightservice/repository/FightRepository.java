package com.ergela.fightservice.repository;

import com.ergela.fightservice.model.Fight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FightRepository extends JpaRepository<Fight, Long> {
    
    List<Fight> findByStatus(String status);
    
    List<Fight> findByFighter1IdOrFighter2Id(Long fighter1Id, Long fighter2Id);
    
    List<Fight> findByFighter1Id(Long fighter1Id);
    
    List<Fight> findByFighter2Id(Long fighter2Id);
    
    List<Fight> findByScheduledDateBetween(LocalDateTime start, LocalDateTime end);
    
    Optional<Fight> findByFighter1IdAndFighter2IdAndStatus(Long fighter1Id, Long fighter2Id, String status);
}
