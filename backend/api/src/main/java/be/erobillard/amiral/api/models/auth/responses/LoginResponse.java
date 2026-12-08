package be.erobillard.amiral.api.models.auth.responses;

import be.erobillard.amiral.bll.models.auth.results.AuthResult;

public record LoginResponse(
        String firstname,
        String username,
        String token
) {
    public static LoginResponse fromAuthResult(AuthResult auth) {
        return new LoginResponse(auth.firstname(), auth.username(), auth.token());
    }
}
