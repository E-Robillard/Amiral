package be.erobillard.amiral.bll.models.user.results;

import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.dl.entities.MemberInvitation;

import java.time.Instant;

public record InvitationResult(
        Long id,
        String code,
        SpaceItemResult space,
        InvitationSourceResult from,
        String to,
        Instant expires_at
) {
    public static InvitationResult fromInvitation(MemberInvitation invite) {
        return new InvitationResult(
                invite.getId(),
                invite.getCode(),
                new SpaceItemResult(invite.getSpace().getId(), invite.getSpace().getName()),
                new InvitationSourceResult(invite.getSource().getEmail(), invite.getSource().getFirstname()),
                invite.getTargetEmail(),
                invite.getExpiresAt()
        );
    }
}