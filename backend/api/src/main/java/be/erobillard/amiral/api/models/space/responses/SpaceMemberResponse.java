package be.erobillard.amiral.api.models.space.responses;

import be.erobillard.amiral.bll.models.space.results.SpaceMemberResult;

public record SpaceMemberResponse(
        String email,
        String firstname
) {
    public static SpaceMemberResponse fromResult(SpaceMemberResult result) {
        return new SpaceMemberResponse(result.email(), result.firstname());
    }
}