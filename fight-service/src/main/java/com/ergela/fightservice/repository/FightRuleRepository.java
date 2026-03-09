package com.ergela.fightservice.repository;

import com.ergela.fightservice.model.FightRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FightRuleRepository extends JpaRepository<FightRule, Long> {
    
    List<FightRule> findByFightId(Long fightId);
}
