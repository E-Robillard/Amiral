package be.erobillard.amiral.bll.models.auth.results;

import be.erobillard.amiral.dl.entities.User;

public record AuthenticatedUser(
        Long id,
        String email,
        String firstname
) {
    public static AuthenticatedUser fromUser(User user) {
        return new AuthenticatedUser(user.getId(), user.getEmail(), user.getFirstname());
    }
}
