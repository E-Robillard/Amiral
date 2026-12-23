package be.erobillard.amiral.bll.services.impl;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.services.SpaceService;
import be.erobillard.amiral.dal.repositories.MembershipRepository;
import be.erobillard.amiral.dal.repositories.SpaceRepository;
import be.erobillard.amiral.dal.repositories.UserRepository;
import be.erobillard.amiral.dl.entities.Space;
import be.erobillard.amiral.dl.entities.User;
import be.erobillard.amiral.dl.enums.Permission;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service @AllArgsConstructor
public class SpaceServiceImpl implements SpaceService {

    private final SpaceRepository spaceRepository;
    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;

    @Override
    public List<SpaceItemResult> getSpaceForUser(Long userId) {

        List<Space> spaces = spaceRepository.listSpaceFromUserId(userId);

        return spaces.stream().map(SpaceItemResult::fromSpace).toList();
    }

    @Override
    public SpaceItemResult createSpace(@NonNull String name, AuthenticatedUser connected) {

        User creator = userRepository.findById(connected.id()).orElseThrow(() -> new RuntimeException("User does not exist."));
        Space request = new Space(creator, name);
        request.addMember(creator, Arrays.stream(Permission.values()).collect(Collectors.toSet()));

        return SpaceItemResult.fromSpace(spaceRepository.save(request));
    }

    @Override
    public void updateSpace(Long spaceId, String name, AuthenticatedUser connected) {
        if (!membershipRepository.hasPermission(connected.id(), spaceId, Permission.SPACE_MANAGE)) throw new RuntimeException("Permission denied.");
        Space space = spaceRepository.findById(spaceId).orElseThrow(() -> new RuntimeException("Space does not exist."));

        space.setName(name);

        spaceRepository.save(space);
    }

    @Override
    public List<String> listPermissionForUser(Long spaceId, Long userId) {
        return membershipRepository.getPermissionsByUserAndSpace(userId, spaceId)
                .stream().sorted().map(Enum::name).toList();
    }

}
