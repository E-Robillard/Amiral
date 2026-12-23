package be.erobillard.amiral.api.models.user.responses;

import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;
import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public record MenuResponse(
        String email,
        String firstname,
        List<SpaceDetails> spaces,
        List<InvitationResponse> invites
) {
    public static MenuResponse fromAccessAndInviteResult(
        AuthenticatedUser user,
        Map<SpaceItemResult, List<String>> access,
        List<InvitationResult> invite
    ) {
        return new MenuResponse(
                user.email(),
                user.firstname(),
                access.keySet().stream().map(space ->
                        SpaceDetails.fromSpaceItemAndAccess(space, access.getOrDefault(space, Collections.emptyList()))
                ).toList(),
                invite.stream().map(InvitationResponse::fromInvitationResult).toList()
        );
    }
}

record SpaceDetails(
        Long id,
        String name,
        List<String> permissions
) {
    public static SpaceDetails fromSpaceItemAndAccess(SpaceItemResult space, List<String> access) {
        return new SpaceDetails(space.id(), space.name(), access);
    }
}

record InvitationResponse(
        String code,
        SpaceResponse space,
        FromResponse from
){
    public static InvitationResponse fromInvitationResult(InvitationResult invite) {
        return new InvitationResponse(
                invite.code(),
                new SpaceResponse(invite.space().id(), invite.space().name()),
                new FromResponse(invite.from().email(), invite.from().name())
        );
    }
}

record SpaceResponse(
        Long id,
        String name
) {}

record FromResponse(
        String email,
        String firstname
) {}