package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "fight_history", schema = "fight_club")
public class FightHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "fight_id", nullable = false)
    private Fight fight;

    @Column(name = "round_number")
    private Integer roundNumber;

    @Column(name = "event_type", length = 100)
    private String eventType;

    @Lob
    @Column(name = "event_description")
    private String eventDescription;

    @Column(name = "event_timestamp")
    private Instant eventTimestamp;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "creation_date")
    private Instant creationDate;


}