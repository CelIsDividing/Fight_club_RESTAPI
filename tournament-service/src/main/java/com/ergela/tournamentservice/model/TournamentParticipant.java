package com.ergela.tournamentservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tournament_participant")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TournamentParticipant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tournament_id", nullable = false)
    private Long tournamentId;
    
    @Column(name = "fighter_id", nullable = false)
    private Long fighterId;
    
    @Column(nullable = false)
    private Integer seed; // Seed u turniru
    
    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, ELIMINATED, WINNER
    
    @Column(name = "wins_count")
    private Integer winsCount = 0;
    
    @Column(name = "losses_count")
    private Integer lossesCount = 0;
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
