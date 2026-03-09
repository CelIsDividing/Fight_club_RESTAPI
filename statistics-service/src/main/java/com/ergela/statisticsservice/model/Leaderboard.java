package com.ergela.statisticsservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "leaderboard")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Leaderboard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fighter_id", nullable = false)
    private Long fighterId;
    
    @Column(name = "fighter_name")
    private String fighterName;
    
    @Column(name = "position")
    private Integer position;
    
    @Column(name = "total_wins")
    private Integer totalWins = 0;
    
    @Column(name = "total_losses")
    private Integer totalLosses = 0;
    
    @Column(name = "total_draws")
    private Integer totalDraws = 0;
    
    @Column(name = "weight_class")
    private String weightClass;
    
    @Column(name = "last_fight_date")
    private LocalDateTime lastFightDate;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
