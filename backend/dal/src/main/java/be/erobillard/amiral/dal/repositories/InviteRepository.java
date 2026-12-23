package be.erobillard.amiral.dal.repositories;

import be.erobillard.amiral.dl.entities.MemberInvitation;
import be.erobillard.amiral.dl.enums.InvitationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface InviteRepository extends JpaRepository<MemberInvitation, Long> {

    @Query("""
        select i from MemberInvitation i join fetch i.source
        where i.status = :status
          and i.target.id = :userId
          and i.expiresAt > :now
    """)
    List<MemberInvitation> findAllByTargetIdAndStatusAndNotExpired(
        @Param("userId") Long userId,
        @Param("status") InvitationStatus status,
        @Param("now") Instant now
    );

    @Modifying(clearAutomatically = true)
    @Query("""
        update MemberInvitation i
        set i.status = :expired
        where i.status = :pending and i.expiresAt < :now
        """)
    int markExpired(@Param("pending") InvitationStatus pending, @Param("expired") InvitationStatus expired, @Param("now") Instant now);

    @Query("""
        select i from MemberInvitation i
        where i.source.id = :sourceId and i.status = :pending and i.expiresAt > :now
    """)
    List<MemberInvitation> findAllByStatusAndSourceId(
        @Param("sourceId") Long sourceId,
        @Param("pending") InvitationStatus pending,
        @Param("now") Instant now
    );

    @Query("""
        select case when count(i) >= 1 then true else false end
        from MemberInvitation i
        where i.source.id = :sourceId and i.status = :pending and i.expiresAt > :now
    """)
    boolean reachedMaxPendingCount(
        @Param("sourceId") Long sourceId,
        @Param("pending") InvitationStatus pending,
        @Param("now") Instant now
    );

    @Query("""
        select i from MemberInvitation i
        where i.space.id = :spaceId and i.targetEmail = :email and i.source.id = :sourceId and i.expiresAt > :now
        and i.target is not null
    """)
    Optional<MemberInvitation> findBySpaceIdAndTargetEmailAndSourceId(
            @Param("spaceId") Long spaceId,
            @Param("email") String email,
            @Param("sourceId") Long sourceId,
            @Param("now") Instant now);
}
