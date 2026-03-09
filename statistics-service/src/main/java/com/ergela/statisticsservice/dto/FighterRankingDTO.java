package com.ergela.statisticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterRankingDTO {
    
    private Long id;
    
    private Long fighterId;
    
    private String fighterName;
    
    private Integer rank;
    
    private BigDecimal ratingPoints;
    
    private Integer totalFights;
    
    private Integer winsCount;
    
    private Integer lossesCount;
    
    private BigDecimal winPercentage;
}
