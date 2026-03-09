package com.ergela.fightservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "fight_rules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FightRule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fight_id", nullable = false)
    private Long fightId;
    
    @NotBlank(message = "Rule name is required")
    @Column(name = "rule_name", nullable = false)
    private String ruleName;
    
    @Column(name = "rule_description", columnDefinition = "TEXT")
    private String ruleDescription;
    
    @Column(name = "rule_type")
    private String ruleType; // WEIGHT_CLASS, EXPERIENCE_LEVEL, ROUNDS, VENUE, etc.
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
