package be.erobillard.amiral.api.controllers;

import be.erobillard.amiral.api.models.space.requests.CreateSpaceRequest;
import be.erobillard.amiral.api.models.space.responses.SpaceItemResponse;
import be.erobillard.amiral.bll.models.auth.results.AuthenticatedUser;
import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;
import be.erobillard.amiral.bll.services.InvitationService;
import be.erobillard.amiral.bll.services.SpaceService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("space")
@AllArgsConstructor
public class SpaceController {

    private final SpaceService spaceService;
    private final InvitationService invitationService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping()
    public ResponseEntity<List<SpaceItemResponse>> list(
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        List<SpaceItemResult> result = spaceService.getSpaceForUser(connected.id());
        List<SpaceItemResponse> response = result.stream().map(SpaceItemResponse::fromResult).toList();

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping()
    public ResponseEntity<Void> create(
            @Valid @RequestBody CreateSpaceRequest request,
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        spaceService.createSpace(request.name(), connected);

        return ResponseEntity.ok().build();
    }

    @PreAuthorize("isAuthenticated()")
    @PutMapping("{spaceId}")
    public ResponseEntity<Void> modify(
            @PathVariable Long spaceId,
            @Valid @RequestBody CreateSpaceRequest request,
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        spaceService.updateSpace(spaceId, request.name(), connected);

        return ResponseEntity.ok().build();
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("{spaceId}/invite")
    public ResponseEntity<List<String>> sendInvitation(
            @PathVariable Long spaceId,
            @RequestParam @Email String email,
            @RequestParam(required = false) String code,
            @AuthenticationPrincipal AuthenticatedUser connected
    ) {
        if (code != null) {
            invitationService.acceptInvitation(spaceId, email, code, connected);
        } else {
            invitationService.sendInvitation(spaceId, email, connected);
        }

        return ResponseEntity.ok().build();
    }

}
