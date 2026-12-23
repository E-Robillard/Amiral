package be.erobillard.amiral.bll.services.impl;

import be.erobillard.amiral.bll.models.calendar.commands.CreateEventCommand;
import be.erobillard.amiral.bll.models.calendar.results.CalendarItemResult;
import be.erobillard.amiral.bll.models.utils.OccurrenceRange;
import be.erobillard.amiral.bll.services.CalendarService;
import be.erobillard.amiral.bll.utils.RepeatUtils;
import be.erobillard.amiral.dal.repositories.CalendarRepository;
import be.erobillard.amiral.dal.repositories.MembershipRepository;
import be.erobillard.amiral.dal.repositories.SpaceRepository;
import be.erobillard.amiral.dl.entities.CalendarEvent;
import be.erobillard.amiral.dl.entities.Repeat;
import be.erobillard.amiral.dl.entities.Space;
import be.erobillard.amiral.dl.enums.Permission;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service @RequiredArgsConstructor
public class CalendarServiceImpl implements CalendarService {

    private final CalendarRepository calendarRepository;
    private final MembershipRepository membershipRepository;
    private final SpaceRepository spaceRepository;

    @Override
    public List<CalendarItemResult> view(Long spaceId, LocalDate from, LocalDate to, Long userId) {
        if (!membershipRepository.hasPermission(userId, spaceId, Permission.CALENDAR_VIEW))
            throw new RuntimeException("Permission denied.");

        List<CalendarEvent> candidates = calendarRepository.findAllCandidateBetween(spaceId, userId, from, to);
        List<CalendarItemResult> results = new ArrayList<>();

        for (CalendarEvent candidate : candidates) {
            CalendarItemResult result = CalendarItemResult.fromEntity(candidate);
            Repeat repeat = candidate.getRepeat();

            if (repeat == null) {
                results.add(result);
            } else {
                OccurrenceRange range = RepeatUtils.findOccurrenceRange(result, repeat, from, to);
                for (long n = range.nMin(); n <= range.nMax(); n++) {
                    results.add(RepeatUtils.getOccurrence(result, repeat, n));
                }
            }
        }

        return results;
    }

    @Override
    public void create(Long spaceId, CreateEventCommand command, Long userId) {
        if (!membershipRepository.hasPermission(userId, spaceId, Permission.CALENDAR_MODIFY))
            throw new RuntimeException("Permission denied.");
        Space space = spaceRepository.findById(spaceId).orElseThrow(() -> new RuntimeException("Space does not exist."));

        CalendarEvent event = command.toEntity(space);
        validate(event);

        calendarRepository.save(event);
    }

    public void validate(CalendarEvent event) {
        LocalDateTime start = LocalDateTime.of(
            event.getStartDate(),
            event.getStartTime() != null ? event.getStartTime() : LocalTime.MIN);

        LocalDateTime end = LocalDateTime.of(
            event.getEndDate(),
            event.getEndTime() != null ? event.getEndTime() : LocalTime.MAX.minusNanos(1));

        if (end.isBefore(start)) throw new RuntimeException("Invalid start or end");

        Repeat r = event.getRepeat();
        if (r != null) {
            if (event.getRepeat().getUnit() == null)
                throw new IllegalArgumentException("Invalid repeat unit");
            if (event.getRepeat().getInterval() < 1)
                throw new IllegalArgumentException("Invalid interval");

            long durationDays = ChronoUnit.DAYS.between(event.getStartDate(), event.getEndDate());
            long periodDays = switch (r.getUnit()) {
                case DAY   -> r.getInterval();
                case WEEK -> r.getInterval() * 7L;
                case MONTH -> r.getInterval() * 28L; // minimum value
                case YEAR  -> r.getInterval() * 365L; // minimum value
            };
            if (durationDays >= periodDays)
                throw new IllegalArgumentException("Interval shorter than event duration");
        }
    }
}
