package be.erobillard.amiral.api.controllers;

import be.erobillard.amiral.api.models.calendar.requests.CreateEventRequest;
import be.erobillard.amiral.api.models.calendar.responses.CalendarItemResponse;
import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.calendar.results.CalendarItemResult;
import be.erobillard.amiral.bll.services.CalendarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController @RequestMapping("space/{spaceId}/calendar")
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<CalendarItemResponse>> view(
            @PathVariable Long spaceId,
            @RequestParam(name = "from", required = false) LocalDate from,
            @RequestParam(name = "limit", required = false, defaultValue = "7") int limit,
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        if (limit > 35) throw new RuntimeException("Limit out of bound");

        if (from == null) from = LocalDate.now();
        LocalDate to = from.plusDays(limit);
        List<CalendarItemResult> events = calendarService.view(spaceId, from, to, connected.id());

        List<CalendarItemResponse> response = events.stream().map(CalendarItemResponse::fromItemResult).toList();
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<Void> create(
            @PathVariable Long spaceId,
            @RequestBody CreateEventRequest request,
            BindingResult errors,
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        calendarService.create(spaceId, request.toCommand(), connected.id());

        return ResponseEntity.ok().build();
    }

}
