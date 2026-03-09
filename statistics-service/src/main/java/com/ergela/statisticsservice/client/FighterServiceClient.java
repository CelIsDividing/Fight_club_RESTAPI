package com.ergela.statisticsservice.client;

import com.ergela.statisticsservice.dto.FighterInfoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "fighter-service", url = "http://localhost:8001")
public interface FighterServiceClient {
    
    @GetMapping("/api/fighters/{id}")
    FighterInfoDTO getFighterById(@PathVariable Long id);
}
