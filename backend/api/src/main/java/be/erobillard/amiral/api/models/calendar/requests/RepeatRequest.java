package be.erobillard.amiral.api.models.calendar.requests;

import jakarta.validation.constraints.NotNull;

public record RepeatRequest(
        @NotNull RepeatUnit unit,
        @NotNull Integer interval
) {}