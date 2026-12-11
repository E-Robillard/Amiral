package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;

public interface InvitationService {
    void sendInvitation(Long spaceId, String email, AuthenticatedUser connected);
    void acceptInvitation(Long spaceId, String email, String code, AuthenticatedUser connected);

    void markOutdated();
}