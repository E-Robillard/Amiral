package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.calendar.commands.CreateEventCommand;
import be.erobillard.amiral.bll.models.calendar.results.CalendarItemResult;

import java.time.LocalDate;
import java.util.List;

public interface CalendarService {
    List<CalendarItemResult> view(Long spaceId, LocalDate from, LocalDate to, Long userId);

    void create(Long spaceId, CreateEventCommand event, Long userId);
}
