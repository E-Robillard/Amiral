package be.erobillard.amiral.bll.models.user.results;

import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.dl.entities.MemberInvitation;

public record InvitationResult(
        Long id,
        String code,
        SpaceItemResult space,
        InvitationSourceResult from
) {
    public static InvitationResult fromInvitation(MemberInvitation invite) {
        return new InvitationResult(
                invite.getId(),
                invite.getCode(),
                new SpaceItemResult(invite.getSpace().getId(), invite.getSpace().getName()),
                new InvitationSourceResult(invite.getSource().getEmail(), invite.getSource().getFirstname())
        );
    }
}