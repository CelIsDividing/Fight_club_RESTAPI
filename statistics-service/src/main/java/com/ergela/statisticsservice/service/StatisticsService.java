package com.ergela.statisticsservice.service;

import com.ergela.statisticsservice.client.FighterServiceClient;
import com.ergela.statisticsservice.dto.FighterInfoDTO;
import com.ergela.statisticsservice.dto.FighterRankingDTO;
import com.ergela.statisticsservice.dto.LeaderboardDTO;
import com.ergela.statisticsservice.exception.StatisticsNotFoundException;
import com.ergela.statisticsservice.model.FighterRanking;
import com.ergela.statisticsservice.model.Leaderboard;
import com.ergela.statisticsservice.model.SeasonStatistics;
import com.ergela.statisticsservice.repository.FighterRankingRepository;
import com.ergela.statisticsservice.repository.LeaderboardRepository;
import com.ergela.statisticsservice.repository.SeasonStatisticsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class StatisticsService {
    
    private final FighterRankingRepository rankingRepository;
    private final LeaderboardRepository leaderboardRepository;
    private final SeasonStatisticsRepository seasonRepository;
    private final FighterServiceClient fighterServiceClient;
    
    /**
     * Ažuriraj ranking za borca
     */
    public FighterRankingDTO updateFighterRanking(Long fighterId) {
        // Preuzmi podatke o borcu
        FighterInfoDTO fighter = fighterServiceClient.getFighterById(fighterId);
        
        if (fighter == null) {
            throw new StatisticsNotFoundException("Fighter not found with id: " + fighterId);
        }
        
        // Pronađi ili kreiraj ranking entitet
        FighterRanking ranking = rankingRepository.findByFighterId(fighterId)
                .orElse(new FighterRanking());
        
        // Ažuriraj podatke
        ranking.setFighterId(fighterId);
        ranking.setFighterName(fighter.getName());
        ranking.setWinsCount(fighter.getTotalWins() != null ? fighter.getTotalWins() : 0);
        ranking.setLossesCount(fighter.getTotalLosses() != null ? fighter.getTotalLosses() : 0);
        
        int totalFights = ranking.getWinsCount() + ranking.getLossesCount();
        ranking.setTotalFights(totalFights);
        
        // Izračunaj win percentage
        if (totalFights > 0) {
            BigDecimal winPercentage = new BigDecimal(ranking.getWinsCount())
                    .divide(new BigDecimal(totalFights), 2, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal(100));
            ranking.setWinPercentage(winPercentage);
        } else {
            ranking.setWinPercentage(new BigDecimal("0"));
        }
        
        // Izračunaj rating points
        BigDecimal ratingPoints = new BigDecimal(ranking.getWinsCount() * 10 
                + fighter.getSkillLevel() * 5 
                + fighter.getExperienceYears() * 2);
        ranking.setRatingPoints(ratingPoints);
        
        FighterRanking saved = rankingRepository.save(ranking);
        return convertToRankingDTO(saved);
    }
    
    /**
     * Dobij ranking za borca
     */
    public FighterRankingDTO getFighterRanking(Long fighterId) {
        FighterRanking ranking = rankingRepository.findByFighterId(fighterId)
                .orElseThrow(() -> new StatisticsNotFoundException("Ranking not found for fighter: " + fighterId));
        return convertToRankingDTO(ranking);
    }
    
    /**
     * Dobij top 10 boraca
     */
    public List<FighterRankingDTO> getTop10Fighters() {
        return rankingRepository.findTop10ByOrderByRankAsc().stream()
                .map(this::convertToRankingDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij kompletan ranking
     */
    public List<FighterRankingDTO> getCompleteRanking() {
        // Prvo ažuriraj sve rankinge
        recalculateAllRankings();
        
        return rankingRepository.findAllByOrderByRankAsc().stream()
                .map(this::convertToRankingDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Ažuriraj leaderboard
     */
    public LeaderboardDTO updateLeaderboard(Long fighterId) {
        FighterInfoDTO fighter = fighterServiceClient.getFighterById(fighterId);
        
        if (fighter == null) {
            throw new StatisticsNotFoundException("Fighter not found with id: " + fighterId);
        }
        
        Leaderboard leaderboard = leaderboardRepository.findByFighterId(fighterId)
                .orElse(new Leaderboard());
        
        leaderboard.setFighterId(fighterId);
        leaderboard.setFighterName(fighter.getName());
        leaderboard.setTotalWins(fighter.getTotalWins() != null ? fighter.getTotalWins() : 0);
        leaderboard.setTotalLosses(fighter.getTotalLosses() != null ? fighter.getTotalLosses() : 0);
        leaderboard.setTotalDraws(fighter.getTotalDraws() != null ? fighter.getTotalDraws() : 0);
        leaderboard.setWeightClass(fighter.getWeightClass());
        leaderboard.setLastFightDate(LocalDateTime.now());
        
        Leaderboard saved = leaderboardRepository.save(leaderboard);
        return convertToLeaderboardDTO(saved);
    }
    
    /**
     * Dobij leaderboard po težinskoj kategoriji
     */
    public List<LeaderboardDTO> getLeaderboardByWeightClass(String weightClass) {
        return leaderboardRepository.findByWeightClass(weightClass).stream()
                .map(this::convertToLeaderboardDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dobij kompletan leaderboard
     */
    public List<LeaderboardDTO> getCompleteLeaderboard() {
        return leaderboardRepository.findAllByOrderByPositionAsc().stream()
                .map(this::convertToLeaderboardDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Dodaj/Ažuriraj season statistics
     */
    public SeasonStatistics updateSeasonStatistics(Long fighterId, String result) {
        int currentYear = Year.now().getValue();
        
        SeasonStatistics stats = seasonRepository
                .findBySeasonYearAndFighterId(currentYear, fighterId)
                .orElse(new SeasonStatistics());
        
        stats.setSeasonYear(currentYear);
        stats.setFighterId(fighterId);
        
        FighterInfoDTO fighter = fighterServiceClient.getFighterById(fighterId);
        stats.setFighterName(fighter.getName());
        
        if ("WIN".equals(result)) {
            stats.setSeasonWins(stats.getSeasonWins() + 1);
        } else if ("LOSS".equals(result)) {
            stats.setSeasonLosses(stats.getSeasonLosses() + 1);
        } else if ("DRAW".equals(result)) {
            stats.setSeasonDraws(stats.getSeasonDraws() + 1);
        }
        
        stats.setTotalFightsThisSeason(stats.getSeasonWins() + stats.getSeasonLosses() + stats.getSeasonDraws());
        
        return seasonRepository.save(stats);
    }
    
    /**
     * Dobij season statistics za period
     */
    public List<SeasonStatistics> getSeasonStatistics(Integer seasonYear) {
        return seasonRepository.findBySeasonYear(seasonYear);
    }
    
    /**
     * Dobij season statistics za borca
     */
    public List<SeasonStatistics> getFighterSeasonStatistics(Long fighterId) {
        return seasonRepository.findByFighterId(fighterId);
    }
    
    /**
     * Recalculate all rankings - koristi se periodički
     */
    public void recalculateAllRankings() {
        List<FighterRanking> allRankings = rankingRepository.findAll();
        
        // Sortiraj po rating points
        List<FighterRanking> sortedByPoints = allRankings.stream()
                .sorted((r1, r2) -> r2.getRatingPoints().compareTo(r1.getRatingPoints()))
                .collect(Collectors.toList());
        
        // Dodeli rangove
        for (int i = 0; i < sortedByPoints.size(); i++) {
            sortedByPoints.get(i).setRank(i + 1);
        }
        
        rankingRepository.saveAll(sortedByPoints);
    }
    
    /**
     * Konvertuj FighterRanking u DTO
     */
    private FighterRankingDTO convertToRankingDTO(FighterRanking ranking) {
        return new FighterRankingDTO(
                ranking.getId(),
                ranking.getFighterId(),
                ranking.getFighterName(),
                ranking.getRank(),
                ranking.getRatingPoints(),
                ranking.getTotalFights(),
                ranking.getWinsCount(),
                ranking.getLossesCount(),
                ranking.getWinPercentage()
        );
    }
    
    /**
     * Konvertuj Leaderboard u DTO
     */
    private LeaderboardDTO convertToLeaderboardDTO(Leaderboard leaderboard) {
        return new LeaderboardDTO(
                leaderboard.getId(),
                leaderboard.getFighterId(),
                leaderboard.getFighterName(),
                leaderboard.getPosition(),
                leaderboard.getTotalWins(),
                leaderboard.getTotalLosses(),
                leaderboard.getTotalDraws(),
                leaderboard.getWeightClass()
        );
    }
}
