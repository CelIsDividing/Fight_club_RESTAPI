package com.ergela.fightservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FightDTO {
    
    private Long id;
    
    @NotNull(message = "Fighter 1 ID is required")
    private Long fighter1Id;
    
    @NotNull(message = "Fighter 2 ID is required")
    private Long fighter2Id;
    
    private Long winnerId;
    
    private String status;
    
    private String fightType;
    
    private LocalDateTime scheduledDate;
    
    private LocalDateTime startDate;
    
    private LocalDateTime endDate;
    
    private Integer durationMinutes;
    
    private Integer rounds;
    
    private String resultType;
    
    // Dodatne informacije za odgovor
    private Double fighter1WinProbability;
    
    private Double fighter2WinProbability;
}
