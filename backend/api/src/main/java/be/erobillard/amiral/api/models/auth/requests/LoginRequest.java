package be.erobillard.amiral.api.models.auth.requests;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.Email;

public record LoginRequest(
        @Email @Nonnull String email,
        @Nonnull String password
) {}
