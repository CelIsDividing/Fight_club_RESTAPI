package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "fighter", schema = "fight_club")
public class Fighter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "weight_class", length = 50)
    private String weightClass;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "nationality", length = 100)
    private String nationality;

    @ColumnDefault("0")
    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(name = "skill_level")
    private Integer skillLevel;

    @ColumnDefault("0")
    @Column(name = "total_wins")
    private Integer totalWins;

    @ColumnDefault("0")
    @Column(name = "total_losses")
    private Integer totalLosses;

    @ColumnDefault("0")
    @Column(name = "total_draws")
    private Integer totalDraws;

    @ColumnDefault("'ACTIVE'")
    @Column(name = "status", length = 50)
    private String status;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "last_update")
    private Instant lastUpdate;


}