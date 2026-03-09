package com.ergela.tournamentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "fight-service", url = "http://localhost:8002")
public interface FightServiceClient {
    
    @PostMapping("/api/fights/schedule")
    Object scheduleFight(
            @RequestParam Long fighter1Id,
            @RequestParam Long fighter2Id,
            @RequestParam String fightType);
}
