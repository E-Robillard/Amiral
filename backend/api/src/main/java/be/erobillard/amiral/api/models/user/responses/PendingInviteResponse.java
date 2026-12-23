package be.erobillard.amiral.api.models.user.responses;

import be.erobillard.amiral.api.models.user.responses.MenuResponse;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;
import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;

import java.time.Instant;

public record PendingInviteResponse(
        SpaceResponse space,
        String to,
        Instant expires_at
){
    public static PendingInviteResponse fromResult(InvitationResult invite) {
        return new PendingInviteResponse(
                new SpaceResponse(invite.space().id(), invite.space().name()),
                invite.to(),
                invite.expires_at()
        );
    }
}