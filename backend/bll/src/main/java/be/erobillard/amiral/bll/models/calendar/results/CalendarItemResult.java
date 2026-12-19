package be.erobillard.amiral.bll.models.calendar.results;

import be.erobillard.amiral.dl.entities.CalendarEvent;

import java.time.LocalDate;
import java.time.LocalTime;

public record CalendarItemResult(
        Long serieId,
        String name,
        boolean isPrivate,
        LocalDate fromDate,
        LocalTime fromTime,
        LocalDate toDate,
        LocalTime toTime,
        boolean repeatable
) {
    public static CalendarItemResult fromEntity(CalendarEvent event) {
        return new CalendarItemResult(
                event.getId(),
                event.getName(),
                event.isPrivate(),
                event.getStartDate(),
                event.getStartTime(),
                event.getEndDate(),
                event.getEndTime(),
                event.getRepeat() != null
        );
    }

    public CalendarItemResult withDates(LocalDate newStart, LocalDate newEnd) {
        return new CalendarItemResult(serieId(), name(), isPrivate(), newStart, fromTime(), newEnd, toTime(), repeatable());
    }
}