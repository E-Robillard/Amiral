package be.erobillard.amiral.dl.entities;

import be.erobillard.amiral.dl.enums.Permission;
import jakarta.persistence.*;
import lombok.*;

import java.util.EnumSet;
import java.util.Set;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "space_id"}))
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = false, of = {"user", "space"})
public class Membership extends BaseEntity {
    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Space space;

    @Getter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;

    @Getter @Setter
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "permission",
            joinColumns = @JoinColumn(name = "membership_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "permission")
    private Set<Permission> permissions = EnumSet.noneOf(Permission.class);

    public Membership(Space space, User user, Set<Permission> permissions) {
        this.space = space;
        this.user = user;
        this.permissions = permissions;
    }

    @Override
    public String toString() {
        return "Membership(id=" + id + ", " +
                "spaceId=" + space.getId() + ", " +
                "userId=" + user.getId() + ", " +
                "permissions=" + permissions.toString() + ")";
    }
}
