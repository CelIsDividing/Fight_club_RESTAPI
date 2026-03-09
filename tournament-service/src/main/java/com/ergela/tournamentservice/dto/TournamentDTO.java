package com.ergela.tournamentservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TournamentDTO {
    
    private Long id;
    
    @NotBlank(message = "Tournament name is required")
    private String name;
    
    private String description;
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private String tournamentType;
    
    private String status;
    
    @Min(value = 2, message = "Tournament must have at least 2 participants")
    private Integer maxParticipants;
    
    private Integer totalParticipants;
    
    private Long winnerId;
}
