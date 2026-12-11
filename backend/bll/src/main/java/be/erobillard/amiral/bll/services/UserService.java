package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.auth.results.TokenContext;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;

import java.util.List;
import java.util.Map;

public interface UserService {

    AuthenticatedUser getUserFromContext(TokenContext context);

    Map<SpaceItemResult, List<String>> getPermissionForUser(Long userId);
    List<InvitationResult> getReceivedInvitation(Long userId);

}
