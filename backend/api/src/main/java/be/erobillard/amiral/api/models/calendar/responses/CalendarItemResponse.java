package be.erobillard.amiral.api.models.calendar.responses;

import be.erobillard.amiral.bll.models.calendar.results.CalendarItemResult;

import java.time.LocalDate;
import java.time.LocalTime;

public record CalendarItemResponse(
        Long serieId,
        String name,
        boolean isPrivate,
        LocalDate fromDate,
        LocalTime fromTime,
        LocalDate toDate,
        LocalTime toTime,
        boolean repeatable
) {
    public static CalendarItemResponse fromItemResult(CalendarItemResult result) {
        return new CalendarItemResponse(
                result.serieId(),
                result.name(),
                result.isPrivate(),
                result.fromDate(),
                result.fromTime(),
                result.toDate(),
                result.toTime(),
                result.repeatable()
        );
    }
}
