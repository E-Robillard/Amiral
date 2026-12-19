package be.erobillard.amiral.bll.utils;

import be.erobillard.amiral.bll.models.calendar.results.CalendarItemResult;
import be.erobillard.amiral.bll.models.utils.OccurrenceRange;
import be.erobillard.amiral.dl.entities.Repeat;
import be.erobillard.amiral.dl.enums.RepeatUnit;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class RepeatUtils {

    private static ChronoUnit toChronoUnit(RepeatUnit unit) {
        return switch (unit) {
            case DAY -> ChronoUnit.DAYS;
            case WEEK -> ChronoUnit.WEEKS;
            case MONTH -> ChronoUnit.MONTHS;
            case YEAR -> ChronoUnit.YEARS;
        };
    }

    public static OccurrenceRange findOccurrenceRange(CalendarItemResult origin, Repeat repeat, LocalDate from, LocalDate to) {
        LocalDate startDate = origin.fromDate();
        LocalDate endDate = origin.toDate();
        ChronoUnit unit = toChronoUnit(repeat.getUnit());


        LocalDate limit = (repeat.getRepeatUntil() != null && repeat.getRepeatUntil().isBefore(to)) ? repeat.getRepeatUntil() : to;
        if (startDate.isAfter(limit))
            return OccurrenceRange.EMPTY;


        long nMax = unit.between(startDate, limit) / repeat.getInterval();
        if (getOccurrence(origin, repeat, nMax+1).fromDate().isBefore(limit))
            nMax++;


        long nMin = Math.max(0, unit.between(endDate, from) / repeat.getInterval());
        if (getOccurrence(origin, repeat, nMin).toDate().isBefore(from))
            nMin++;

        return new OccurrenceRange(nMin, nMax);
    }

    public static CalendarItemResult getOccurrence(CalendarItemResult origin, Repeat repeat, long n) {
        long duration = ChronoUnit.DAYS.between(origin.fromDate(), origin.toDate());
        LocalDate start = origin.fromDate().plus(n * repeat.getInterval(), toChronoUnit(repeat.getUnit()));
        return origin.withDates(start, start.plusDays(duration));
    }

}

