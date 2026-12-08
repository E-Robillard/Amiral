package be.erobillard.amiral.api.models.auth.requests;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.Email;

import java.time.LocalDate;

public record RegisterRequest(
        @Email @Nonnull String email,
        @Nonnull String firstname,
        @Nonnull LocalDate birth,
        @Nonnull String password
) {}
