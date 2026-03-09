package com.ergela.tournamentservice.repository;

import com.ergela.tournamentservice.model.TournamentParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TournamentParticipantRepository extends JpaRepository<TournamentParticipant, Long> {
    
    List<TournamentParticipant> findByTournamentId(Long tournamentId);
    
    List<TournamentParticipant> findByTournamentIdAndStatus(Long tournamentId, String status);
    
    Optional<TournamentParticipant> findByTournamentIdAndFighterId(Long tournamentId, Long fighterId);
}
