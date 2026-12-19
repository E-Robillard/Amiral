package be.erobillard.amiral.api.models.calendar.requests;

import be.erobillard.amiral.bll.models.calendar.commands.CreateEventCommand;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateEventRequest(
        @NotNull @Size(min = 2, max = 255) String name,
        @JsonProperty("private") boolean isPrivate,
        @NotNull LocalDate fromDate,
        @NotNull LocalTime fromTime,
        @NotNull LocalDate toDate,
        LocalTime toTime,
        RepeatRequest repeat
) {
    public CreateEventCommand toCommand() {
        return new CreateEventCommand(
                name(),
                isPrivate(),
                fromDate(),
                fromTime(),
                toDate(),
                toTime(),
                repeat() != null ? repeat().unit().name() : null,
                repeat() != null ? repeat().interval(): null
        );
    }
}