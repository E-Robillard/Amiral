package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;

import java.util.List;

public interface SpaceService {
    List<SpaceItemResult> getSpaceForUser(Long userId);

    SpaceItemResult createSpace(String name, AuthenticatedUser connected);
    void updateSpace(Long spaceId, String name, AuthenticatedUser connected);

    List<String> listPermissionForUser(Long spaceId, Long userId);
}
