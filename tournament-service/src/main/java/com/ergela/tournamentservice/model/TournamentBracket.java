package com.ergela.tournamentservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tournament_bracket")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TournamentBracket {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tournament_id", nullable = false)
    private Long tournamentId;
    
    @Column(name = "fight_id")
    private Long fightId;
    
    @Column(name = "round_number")
    private Integer roundNumber;
    
    @Column(name = "match_number")
    private Integer matchNumber;
    
    @Column(name = "fighter_1_id")
    private Long fighter1Id;
    
    @Column(name = "fighter_2_id")
    private Long fighter2Id;
    
    @Column(name = "winner_id")
    private Long winnerId;
    
    @Column(nullable = false)
    private String status = "PENDING"; // PENDING, ONGOING, FINISHED
    
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime creationDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}
