package be.erobillard.amiral.bll.models.calendar.commands;

import be.erobillard.amiral.dl.entities.CalendarEvent;
import be.erobillard.amiral.dl.entities.Repeat;
import be.erobillard.amiral.dl.entities.Space;
import be.erobillard.amiral.dl.enums.RepeatUnit;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateEventCommand(
        String name,
        boolean isPrivate,
        LocalDate fromDate,
        LocalTime fromTime,
        LocalDate toDate,
        LocalTime toTime,
        RepeatUnit repeatUnit,
        Integer interval
) {
    public CreateEventCommand(String name, boolean isPrivate, LocalDate fromDate, LocalTime fromTime, LocalDate toDate, LocalTime toTime, String repeatUnit, Integer interval) {
        this(name, isPrivate, fromDate, fromTime, toDate, toTime, repeatUnit != null ? RepeatUnit.valueOf(repeatUnit) : null, interval);
    }

    public CalendarEvent toEntity(Space space) {
        return new CalendarEvent(
            name(),
            space,
            isPrivate(),
            fromDate(),
            fromTime(),
            toDate(),
            toTime(),
            (repeatUnit() != null && interval() != null)
                    ? new Repeat(repeatUnit(), interval())
                    : null
        );
    }
}
