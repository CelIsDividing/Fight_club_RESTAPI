package com.ergela.statisticsservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fighter_ranking")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterRanking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fighter_id", nullable = false, unique = true)
    private Long fighterId;
    
    @Column(name = "fighter_name")
    private String fighterName;
    
    @Column(nullable = false)
    private Integer rank;
    
    @Column(name = "rating_points")
    private BigDecimal ratingPoints = new BigDecimal("0");
    
    @Column(name = "total_fights")
    private Integer totalFights = 0;
    
    @Column(name = "wins_count")
    private Integer winsCount = 0;
    
    @Column(name = "losses_count")
    private Integer lossesCount = 0;
    
    @Column(name = "win_percentage")
    private BigDecimal winPercentage = new BigDecimal("0");
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
        lastUpdate = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        lastUpdate = LocalDateTime.now();
    }
}
