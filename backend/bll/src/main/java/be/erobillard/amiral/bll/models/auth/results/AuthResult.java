package be.erobillard.amiral.bll.models.auth.results;

import be.erobillard.amiral.dl.entities.User;

public record AuthResult(
    Long id,
    String username,
    String firstname,
    String token
) {
    public static AuthResult fromUserAndToken(User user, String token) {
        return new AuthResult(user.getId(), user.getEmail(), user.getFirstname(), token);
    }
}
