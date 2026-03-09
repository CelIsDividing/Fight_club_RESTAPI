package com.ergela.tournamentservice.repository;

import com.ergela.tournamentservice.model.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    
    List<Tournament> findByStatus(String status);
    
    List<Tournament> findByTournamentType(String tournamentType);
    
    List<Tournament> findByStartDateBetween(LocalDate start, LocalDate end);
    
    List<Tournament> findAllByOrderByStartDateDesc();
}
