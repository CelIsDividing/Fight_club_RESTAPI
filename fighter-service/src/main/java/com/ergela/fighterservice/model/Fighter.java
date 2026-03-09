package com.ergela.fighterservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "fighter")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fighter {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Fighter name is required")
    @Size(min = 2, max = 100, message = "Fighter name must be between 2 and 100 characters")
    @Column(nullable = false)
    private String name;
    
    @Column(name = "weight_class")
    private String weightClass;
    
    @Column(name = "birth_date")
    private LocalDate birthDate;
    
    @Column(nullable = false)
    private String nationality;
    
    @Column(name = "experience_years")
    @Min(value = 0, message = "Experience years cannot be negative")
    private Integer experienceYears = 0;
    
    @Column(name = "skill_level")
    @Min(value = 0, message = "Skill level must be between 0 and 10")
    @Max(value = 10, message = "Skill level must be between 0 and 10")
    private Integer skillLevel;
    
    @Column(name = "total_wins")
    @Min(value = 0, message = "Total wins cannot be negative")
    private Integer totalWins = 0;
    
    @Column(name = "total_losses")
    @Min(value = 0, message = "Total losses cannot be negative")
    private Integer totalLosses = 0;
    
    @Column(name = "total_draws")
    @Min(value = 0, message = "Total draws cannot be negative")
    private Integer totalDraws = 0;
    
    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, INACTIVE, RETIRED, INJURED
    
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
