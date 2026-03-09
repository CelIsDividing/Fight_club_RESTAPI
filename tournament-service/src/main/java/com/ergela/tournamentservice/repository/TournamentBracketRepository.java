package com.ergela.tournamentservice.repository;

import com.ergela.tournamentservice.model.TournamentBracket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TournamentBracketRepository extends JpaRepository<TournamentBracket, Long> {
    
    List<TournamentBracket> findByTournamentId(Long tournamentId);
    
    List<TournamentBracket> findByTournamentIdAndRoundNumber(Long tournamentId, Integer roundNumber);
    
    List<TournamentBracket> findByTournamentIdAndStatus(Long tournamentId, String status);
}
