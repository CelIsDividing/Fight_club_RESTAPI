package com.ergela.fightservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "fight")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fight {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fighter_1_id", nullable = false)
    @NotNull(message = "Fighter 1 ID is required")
    private Long fighter1Id;
    
    @Column(name = "fighter_2_id", nullable = false)
    @NotNull(message = "Fighter 2 ID is required")
    private Long fighter2Id;
    
    @Column(name = "winner_id")
    private Long winnerId;
    
    @Column(nullable = false)
    private String status = "PENDING"; // PENDING, IN_PROGRESS, FINISHED, CANCELLED
    
    @Column(name = "fight_type")
    private String fightType; // EXHIBITION, TOURNAMENT, CHAMPIONSHIP
    
    @Column(name = "scheduled_date")
    private LocalDateTime scheduledDate;
    
    @Column(name = "start_date")
    private LocalDateTime startDate;
    
    @Column(name = "end_date")
    private LocalDateTime endDate;
    
    @Column(name = "duration_minutes")
    private Integer durationMinutes;
    
    @Column(nullable = false)
    private Integer rounds = 3;
    
    @Column(name = "result_type")
    private String resultType; // KO, SUBMISSION, DECISION, DRAW
    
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
