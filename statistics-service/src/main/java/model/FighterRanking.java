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
@Table(name = "fighter_ranking", schema = "fight_club")
public class FighterRanking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "rank_position", nullable = false)
    private Integer rankPosition;

    @Column(name = "rating_points", precision = 10, scale = 2)
    private BigDecimal ratingPoints;

    @Column(name = "weight_class", length = 50)
    private String weightClass;

    @Column(name = "ranking_date")
    private LocalDate rankingDate;

    @Column(name = "previous_rank")
    private Integer previousRank;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "last_update")
    private Instant lastUpdate;


}