package com.ergela.fighterservice.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FighterDTO {
    
    private Long id;
    
    @NotBlank(message = "Fighter name is required")
    @Size(min = 2, max = 100, message = "Fighter name must be between 2 and 100 characters")
    private String name;
    
    private String weightClass;
    
    private LocalDate birthDate;
    
    @NotBlank(message = "Nationality is required")
    private String nationality;
    
    @Min(value = 0, message = "Experience years cannot be negative")
    private Integer experienceYears;
    
    @Min(value = 0, message = "Skill level must be between 0 and 10")
    @Max(value = 10, message = "Skill level must be between 0 and 10")
    private Integer skillLevel;
    
    @Min(value = 0, message = "Total wins cannot be negative")
    private Integer totalWins;
    
    @Min(value = 0, message = "Total losses cannot be negative")
    private Integer totalLosses;
    
    @Min(value = 0, message = "Total draws cannot be negative")
    private Integer totalDraws;
    
    private String status;
}
