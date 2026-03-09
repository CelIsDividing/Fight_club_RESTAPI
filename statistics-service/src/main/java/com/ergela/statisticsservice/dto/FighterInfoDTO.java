package com.ergela.statisticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterInfoDTO {
    
    private Long id;
    
    private String name;
    
    private String weightClass;
    
    private LocalDate birthDate;
    
    private String nationality;
    
    private Integer experienceYears;
    
    private Integer skillLevel;
    
    private Integer totalWins;
    
    private Integer totalLosses;
    
    private Integer totalDraws;
    
    private String status;
}
