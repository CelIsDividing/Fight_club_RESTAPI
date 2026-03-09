package com.ergela.fightservice.repository;

import com.ergela.fightservice.model.FightHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FightHistoryRepository extends JpaRepository<FightHistory, Long> {
    
    List<FightHistory> findByFightId(Long fightId);
    
    List<FightHistory> findByFightIdAndFighterId(Long fightId, Long fighterId);
    
    List<FightHistory> findByFightIdAndEventType(Long fightId, String eventType);
}
