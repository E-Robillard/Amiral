package be.erobillard.amiral.dal.repositories;

import be.erobillard.amiral.dl.entities.Membership;
import be.erobillard.amiral.dl.enums.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {

    @Query("select m.permissions from Membership m where m.user.id = :userId and m.space.id = :spaceId")
    Set<Permission> getPermissionsByUserAndSpace(@Param("userId") Long userId, @Param("spaceId") Long spaceId);

    Set<Membership> getByUserId(Long userId);

    @Query("select case when count(p) > 0 then true else false end " +
            "from Membership m join m.permissions p " +
            "where m.user.id = :userId and m.space.id = :spaceId and p = :permission")
    boolean hasPermission(Long userId, Long spaceId, Permission permission);

}
