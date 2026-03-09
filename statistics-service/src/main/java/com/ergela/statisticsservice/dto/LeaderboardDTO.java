package com.ergela.statisticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardDTO {
    
    private Long id;
    
    private Long fighterId;
    
    private String fighterName;
    
    private Integer position;
    
    private Integer totalWins;
    
    private Integer totalLosses;
    
    private Integer totalDraws;
    
    private String weightClass;
}
