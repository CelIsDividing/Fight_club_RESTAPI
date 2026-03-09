package com.ergela.tournamentservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tournament")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tournament {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Tournament name is required")
    @Column(nullable = false)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "tournament_type")
    private String tournamentType; // KNOCKOUT, LEAGUE, ROUND_ROBIN
    
    @Column(nullable = false)
    private String status = "PLANNING"; // PLANNING, ONGOING, FINISHED, CANCELLED
    
    @Column(name = "max_participants")
    private Integer maxParticipants;
    
    @Column(name = "total_participants")
    private Integer totalParticipants = 0;
    
    @Column(name = "winner_id")
    private Long winnerId;
    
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
