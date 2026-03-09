package com.ergela.statisticsservice.controller;

import com.ergela.statisticsservice.dto.FighterRankingDTO;
import com.ergela.statisticsservice.dto.LeaderboardDTO;
import com.ergela.statisticsservice.model.SeasonStatistics;
import com.ergela.statisticsservice.service.StatisticsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
@AllArgsConstructor
public class StatisticsController {
    
    private final StatisticsService statisticsService;
    
    /**
     * PUT - Ažuriraj ranking za borca
     */
    @PutMapping("/rankings/{fighterId}")
    public ResponseEntity<FighterRankingDTO> updateFighterRanking(@PathVariable Long fighterId) {
        FighterRankingDTO ranking = statisticsService.updateFighterRanking(fighterId);
        return new ResponseEntity<>(ranking, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij ranking za borca
     */
    @GetMapping("/rankings/{fighterId}")
    public ResponseEntity<FighterRankingDTO> getFighterRanking(@PathVariable Long fighterId) {
        FighterRankingDTO ranking = statisticsService.getFighterRanking(fighterId);
        return new ResponseEntity<>(ranking, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij top 10 boraca
     */
    @GetMapping("/rankings/top/10")
    public ResponseEntity<List<FighterRankingDTO>> getTop10Fighters() {
        List<FighterRankingDTO> top10 = statisticsService.getTop10Fighters();
        return new ResponseEntity<>(top10, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij kompletan ranking
     */
    @GetMapping("/rankings")
    public ResponseEntity<List<FighterRankingDTO>> getCompleteRanking() {
        List<FighterRankingDTO> ranking = statisticsService.getCompleteRanking();
        return new ResponseEntity<>(ranking, HttpStatus.OK);
    }
    
    /**
     * PUT - Ažuriraj leaderboard za borca
     */
    @PutMapping("/leaderboard/{fighterId}")
    public ResponseEntity<LeaderboardDTO> updateLeaderboard(@PathVariable Long fighterId) {
        LeaderboardDTO leaderboard = statisticsService.updateLeaderboard(fighterId);
        return new ResponseEntity<>(leaderboard, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij kompletan leaderboard
     */
    @GetMapping("/leaderboard")
    public ResponseEntity<List<LeaderboardDTO>> getCompleteLeaderboard() {
        List<LeaderboardDTO> leaderboard = statisticsService.getCompleteLeaderboard();
        return new ResponseEntity<>(leaderboard, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij leaderboard po težinskoj kategoriji
     */
    @GetMapping("/leaderboard/by-weight-class")
    public ResponseEntity<List<LeaderboardDTO>> getLeaderboardByWeightClass(@RequestParam String weightClass) {
        List<LeaderboardDTO> leaderboard = statisticsService.getLeaderboardByWeightClass(weightClass);
        return new ResponseEntity<>(leaderboard, HttpStatus.OK);
    }
    
    /**
     * POST - Ažuriraj season statistics
     */
    @PostMapping("/season/{fighterId}")
    public ResponseEntity<SeasonStatistics> updateSeasonStatistics(
            @PathVariable Long fighterId,
            @RequestParam String result) {
        SeasonStatistics stats = statisticsService.updateSeasonStatistics(fighterId, result);
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij season statistics za godinu
     */
    @GetMapping("/season/{seasonYear}")
    public ResponseEntity<List<SeasonStatistics>> getSeasonStatistics(@PathVariable Integer seasonYear) {
        List<SeasonStatistics> stats = statisticsService.getSeasonStatistics(seasonYear);
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
    
    /**
     * GET - Dobij season statistics za borca
     */
    @GetMapping("/season/fighter/{fighterId}")
    public ResponseEntity<List<SeasonStatistics>> getFighterSeasonStatistics(@PathVariable Long fighterId) {
        List<SeasonStatistics> stats = statisticsService.getFighterSeasonStatistics(fighterId);
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
    
    /**
     * POST - Recalculate all rankings
     */
    @PostMapping("/recalculate-rankings")
    public ResponseEntity<Void> recalculateRankings() {
        statisticsService.recalculateAllRankings();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
