package be.erobillard.amiral.bll.services.impl;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.auth.results.TokenContext;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;
import be.erobillard.amiral.bll.services.UserService;
import be.erobillard.amiral.dal.repositories.InviteRepository;
import be.erobillard.amiral.dal.repositories.MembershipRepository;
import be.erobillard.amiral.dal.repositories.UserRepository;
import be.erobillard.amiral.dl.entities.Membership;
import be.erobillard.amiral.dl.entities.User;
import be.erobillard.amiral.dl.enums.InvitationStatus;
import be.erobillard.amiral.dl.enums.Permission;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service @RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;
    private final InviteRepository inviteRepository;

    @Override
    public AuthenticatedUser getUserFromContext(TokenContext context) {
        User existing = userRepository.findById(context.userId()).orElseThrow(() -> new RuntimeException("User not found"));
        if (existing.getTokenVersion() != context.versionId()) throw new RuntimeException("Outdated token");

        return AuthenticatedUser.fromUser(existing);
    }

    @Override
    public Map<SpaceItemResult, List<String>> getPermissionForUser(Long userId) {
        return membershipRepository.getByUserId(userId).stream()
                .collect(Collectors.toMap(
                        (Membership membership) -> SpaceItemResult.fromSpace(membership.getSpace()),
                        (Membership membership) -> membership.getPermissions().stream().map(Permission::name).toList()
                ));
    }

    @Override
    public List<InvitationResult> getReceivedInvitation(Long userId) {
        return inviteRepository.findAllByTargetIdAndStatusAndNotExpired(userId, InvitationStatus.PENDING, LocalDateTime.now())
                .stream().map(InvitationResult::fromInvitation).toList();
    }
}
