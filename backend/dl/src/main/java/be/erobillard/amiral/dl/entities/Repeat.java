package be.erobillard.amiral.dl.entities;

import be.erobillard.amiral.dl.enums.RepeatUnit;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Embeddable
@NoArgsConstructor @AllArgsConstructor
public class Repeat {

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    // @Column(nullable = false)
    private RepeatUnit unit;

    @Getter @Setter
    // @Column(nullable = false)
    private int interval;

    @Getter @Setter
    private LocalDate repeatUntil;

    public Repeat(RepeatUnit unit, int interval) {
        this.unit = unit;
        this.interval = interval;
    }
}
