package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fighter_stats", schema = "fight_club")
public class FighterStat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "fighter_id", nullable = false)
    private Fighter fighter;

    @Column(name = "average_fight_duration")
    private Integer averageFightDuration;

    @Column(name = "knockout_ratio", precision = 5, scale = 2)
    private BigDecimal knockoutRatio;

    @Column(name = "win_ratio", precision = 5, scale = 2)
    private BigDecimal winRatio;

    @ColumnDefault("0")
    @Column(name = "submission_wins")
    private Integer submissionWins;

    @ColumnDefault("0")
    @Column(name = "knockout_wins")
    private Integer knockoutWins;

    @ColumnDefault("0")
    @Column(name = "decision_wins")
    private Integer decisionWins;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;


}