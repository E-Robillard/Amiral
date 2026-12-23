package be.erobillard.amiral.bll.models.space.results;

import be.erobillard.amiral.dl.entities.User;

public record SpaceMemberResult(
        String email,
        String firstname
) {
        public static SpaceMemberResult from(User user) {
                return new SpaceMemberResult(user.getEmail(), user.getFirstname());
        }
}