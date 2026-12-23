package be.erobillard.amiral.api.controllers;

import be.erobillard.amiral.api.models.user.responses.MenuResponse;
import be.erobillard.amiral.api.models.user.responses.PendingInviteResponse;
import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.models.user.results.InvitationResult;
import be.erobillard.amiral.bll.services.UserService;
import be.erobillard.amiral.bll.services.InvitationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController @RequestMapping("me")
@AllArgsConstructor
public class UserController {

    private final UserService userService;
    private final InvitationService invitationService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping()
    public ResponseEntity<MenuResponse> describeMenus(
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        Map<SpaceItemResult, List<String>> access = userService.getPermissionForUser(connected.id());
        List<InvitationResult> invite = userService.getReceivedInvitation(connected.id());

        return ResponseEntity.ok(
            MenuResponse.fromAccessAndInviteResult(connected, access, invite)
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("invite/pending")
    public ResponseEntity<List<PendingInviteResponse>> getPendingInvite(
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        List<InvitationResult> results = invitationService.getPendingInvite(connected.id());

        return ResponseEntity.ok(
            results.stream().map(PendingInviteResponse::fromResult).toList()
        );
    }

}
