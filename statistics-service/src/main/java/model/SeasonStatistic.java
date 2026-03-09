package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "season_statistics", schema = "fight_club")
public class SeasonStatistic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "season_name", nullable = false, length = 100)
    private String seasonName;

    @Column(name = "season_start_date", nullable = false)
    private LocalDate seasonStartDate;

    @Column(name = "season_end_date", nullable = false)
    private LocalDate seasonEndDate;

    @ColumnDefault("0")
    @Column(name = "season_wins")
    private Integer seasonWins;

    @ColumnDefault("0")
    @Column(name = "season_losses")
    private Integer seasonLosses;

    @ColumnDefault("0")
    @Column(name = "season_draws")
    private Integer seasonDraws;

    @ColumnDefault("0.00")
    @Column(name = "season_points", precision = 10, scale = 2)
    private BigDecimal seasonPoints;

    @ColumnDefault("0")
    @Column(name = "fight_count")
    private Integer fightCount;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "last_update")
    private Instant lastUpdate;


}