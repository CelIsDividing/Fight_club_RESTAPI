package com.ergela.statisticsservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "season_statistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeasonStatistics {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "season_year")
    private Integer seasonYear;
    
    @Column(name = "fighter_id")
    private Long fighterId;
    
    @Column(name = "fighter_name")
    private String fighterName;
    
    @Column(name = "season_wins")
    private Integer seasonWins = 0;
    
    @Column(name = "season_losses")
    private Integer seasonLosses = 0;
    
    @Column(name = "season_draws")
    private Integer seasonDraws = 0;
    
    @Column(name = "total_fights_this_season")
    private Integer totalFightsThisSeason = 0;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
