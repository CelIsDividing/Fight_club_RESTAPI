package com.ergela.fighterservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fighter_stats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterStats {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fighter_id", nullable = false)
    private Long fighterId;
    
    @Column(name = "average_fight_duration")
    @Min(value = 0, message = "Average fight duration cannot be negative")
    private Integer averageFightDuration; // in minutes
    
    @Column(name = "knockout_ratio")
    private BigDecimal knockoutRatio; // percentage
    
    @Column(name = "win_ratio")
    private BigDecimal winRatio; // percentage
    
    @Column(name = "submission_wins")
    @Min(value = 0, message = "Submission wins cannot be negative")
    private Integer submissionWins = 0;
    
    @Column(name = "knockout_wins")
    @Min(value = 0, message = "Knockout wins cannot be negative")
    private Integer knockoutWins = 0;
    
    @Column(name = "decision_wins")
    @Min(value = 0, message = "Decision wins cannot be negative")
    private Integer decisionWins = 0;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
