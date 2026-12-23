package be.erobillard.amiral.dl.entities;

import be.erobillard.amiral.dl.enums.InvitationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Entity
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = false, of = {"id"}) @ToString(of = {"id", "targetEmail", "status", "expiresAt", "attempts"})
public class MemberInvitation extends BaseEntity {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private User source;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    private User target;

    @Getter
    @Column(nullable = false, updatable = false)
    private String targetEmail;

    @Getter
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Space space;

    @Getter
    @Column(nullable = false, updatable = false)
    private String code;

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    private InvitationStatus status = InvitationStatus.PENDING;

    @Getter
    @Column(nullable = false, updatable = false)
    private Instant expiresAt;

    @Getter
    @Column(nullable = false)
    private int attempts = 0;

    public MemberInvitation(User source, User target, String targetEmail, Space space, String code) {
        this.source = source;
        this.target = target;
        this.targetEmail = targetEmail;
        this.space = space;
        this.code = code;
        this.expiresAt = Instant.now().plus(10, ChronoUnit.MINUTES);
    }

    public void incrementAttempts() {
        attempts++;
    }
}