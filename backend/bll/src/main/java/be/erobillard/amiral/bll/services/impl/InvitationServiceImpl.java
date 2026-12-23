package be.erobillard.amiral.bll.services.impl;

import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceMemberResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;
import be.erobillard.amiral.bll.services.InvitationService;
import be.erobillard.amiral.dal.repositories.InviteRepository;
import be.erobillard.amiral.dal.repositories.MembershipRepository;
import be.erobillard.amiral.dal.repositories.SpaceRepository;
import be.erobillard.amiral.dal.repositories.UserRepository;
import be.erobillard.amiral.dl.entities.MemberInvitation;
import be.erobillard.amiral.dl.entities.Space;
import be.erobillard.amiral.dl.entities.User;
import be.erobillard.amiral.dl.enums.InvitationStatus;
import be.erobillard.amiral.dl.enums.Permission;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.util.Strings;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service @RequiredArgsConstructor
public class InvitationServiceImpl implements InvitationService {

    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final InviteRepository inviteRepository;
    private final SpaceRepository spaceRepository;

    private final int MAX_ATTEMPTS = 3;

    @Override
    public void sendInvitation(Long spaceId, String email, AuthenticatedUser connected) {
        if (
                !membershipRepository.hasPermission(connected.id(), spaceId, Permission.SPACE_MANAGE)
                || inviteRepository.reachedMaxPendingCount(connected.id(), InvitationStatus.PENDING, Instant.now())
        )
            throw new RuntimeException("Permission denied.");

        Space space = spaceRepository.findById(spaceId)
                .orElseThrow(() -> new RuntimeException("Space does not exist."));
        User source = userRepository.findById(connected.id())
                .orElseThrow(() -> new RuntimeException("User does not exist."));
        Optional<User> target = userRepository.getUserByEmail(email);
        if (
            target.isPresent() 
            && space.getMembers().stream().anyMatch((membership) -> membership.getUser().equals(target.get()))
        ) throw new RuntimeException("Already member");

        String code = generateCode(4);
        MemberInvitation invitation = target
                .map(user -> new MemberInvitation(source, user, email, space, code))
                .orElseGet(() -> new MemberInvitation(source, null, email, space, code));

        inviteRepository.save(invitation);
    }

    public String generateCode(int count) {
        ClassPathResource resource = new ClassPathResource("texts/invitcode/fr.txt");

        List<String> rows;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            rows = reader.lines().filter(l -> !l.isBlank())
                    .distinct().toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read fr.txt");
        }

        List<String> selected = new ArrayList<>(count);
        SecureRandom randomizer = new SecureRandom();
        for (int i = 0; i < count ; i++) {
            int rand = randomizer.nextInt(rows.size());
            selected.add(rows.get(rand));
        }
        return Strings.join(selected, '-');
    }

    @Transactional
    @Override
    public SpaceMemberResult acceptInvitation(Long spaceId, String email, String code, AuthenticatedUser connected) {
        MemberInvitation invite = inviteRepository
                .findBySpaceIdAndTargetEmailAndSourceId(spaceId, email, connected.id(), Instant.now())
                .orElseThrow(() -> new RuntimeException("No suitable invitation to accept"));

        if (!invite.getCode().equals(code)) {

            invite.incrementAttempts();
            if (invite.getAttempts() >= MAX_ATTEMPTS)
                invite.setStatus(InvitationStatus.LOCKED);

        } else {
            Space space = invite.getSpace();
            space.addMember(invite.getTarget(), new HashSet<>());
            invite.setStatus(InvitationStatus.ACCEPTED);
            return SpaceMemberResult.from(invite.getTarget());
        }

        return null;
    }

    @Override
    public List<InvitationResult> getPendingInvite(Long userId) {
        List<MemberInvitation> invite = inviteRepository
                .findAllByStatusAndSourceId(userId, InvitationStatus.PENDING, Instant.now());
        
        return invite.stream().map(InvitationResult::fromInvitation).toList();
    }

    @Override
    public void markOutdated() {
        inviteRepository.markExpired(InvitationStatus.PENDING, InvitationStatus.EXPIRED, Instant.now());
    }
}
