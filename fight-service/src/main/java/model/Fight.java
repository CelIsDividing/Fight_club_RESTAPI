package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fight", schema = "fight_club")
public class Fight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ColumnDefault("'PENDING'")
    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "fight_type", length = 50)
    private String fightType;

    @Column(name = "scheduled_date")
    private Instant scheduledDate;

    @Column(name = "start_date")
    private Instant startDate;

    @Column(name = "end_date")
    private Instant endDate;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @ColumnDefault("3")
    @Column(name = "rounds")
    private Integer rounds;

    @Column(name = "result_type", length = 50)
    private String resultType;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "last_update")
    private Instant lastUpdate;


}