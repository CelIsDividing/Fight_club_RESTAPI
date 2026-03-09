package com.ergela.fightservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "fight_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FightHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fight_id", nullable = false)
    private Long fightId;
    
    @Column(name = "fighter_id", nullable = false)
    private Long fighterId;
    
    @Column(name = "round_number")
    private Integer roundNumber;
    
    @Column(name = "event_type")
    private String eventType; // ROUND_START, ROUND_END, KNOCKOUT, SUBMISSION, INJURY, WARNING, POINTS
    
    @Column(name = "event_description", columnDefinition = "TEXT")
    private String eventDescription;
    
    @Column(name = "event_timestamp")
    private LocalDateTime eventTimestamp;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
