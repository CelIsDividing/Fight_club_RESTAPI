package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "leaderboard", schema = "fight_club")
public class Leaderboard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "current_position")
    private Integer currentPosition;

    @Column(name = "total_points", precision = 12, scale = 2)
    private BigDecimal totalPoints;

    @ColumnDefault("0")
    @Column(name = "wins")
    private Integer wins;

    @ColumnDefault("0")
    @Column(name = "losses")
    private Integer losses;

    @ColumnDefault("0")
    @Column(name = "draws")
    private Integer draws;

    @Column(name = "last_fight_date")
    private Instant lastFightDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "last_update")
    private Instant lastUpdate;


}