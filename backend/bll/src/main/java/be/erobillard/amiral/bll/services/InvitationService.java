package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceMemberResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;

import java.util.List;

public interface InvitationService {
    void sendInvitation(Long spaceId, String email, AuthenticatedUser connected);
    SpaceMemberResult acceptInvitation(Long spaceId, String email, String code, AuthenticatedUser connected);
    List<InvitationResult> getPendingInvite(Long userId);

    void markOutdated();
}