package be.erobillard.amiral.dl.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = false, of={"id", "name"}) @ToString(of = {"id", "name", "isPrivate"})
public class CalendarEvent extends BaseEntity {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter @Setter
    @Column(nullable = false)
    private String name;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Space space;

    @Getter @Setter
    private boolean isPrivate;

    @Getter @Setter
    @Column(nullable = false)
    private LocalDate startDate;

    @Getter @Setter
    private LocalTime startTime;

    @Getter @Setter
    @Column(nullable = false)
    private LocalDate endDate;

    @Getter @Setter
    private LocalTime endTime;

    @Getter @Setter @Embedded
    private Repeat repeat;

    public CalendarEvent(String name, Space space, boolean isPrivate, LocalDate startDate, LocalTime startTime, LocalDate endDate, LocalTime endTime, Repeat repeat) {
        this.name = name;
        this.space = space;
        this.isPrivate = isPrivate;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.repeat = repeat;
    }
}