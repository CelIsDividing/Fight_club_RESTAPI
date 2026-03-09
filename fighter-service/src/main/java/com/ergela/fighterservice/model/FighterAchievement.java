package com.ergela.fighterservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "fighter_achievements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterAchievement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fighter_id", nullable = false)
    private Long fighterId;
    
    @NotBlank(message = "Achievement name is required")
    @Column(name = "achievement_name", nullable = false)
    private String achievementName;
    
    @Column(name = "achieved_date")
    private LocalDate achievedDate;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
