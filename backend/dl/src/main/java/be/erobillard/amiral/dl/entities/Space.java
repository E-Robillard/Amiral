package be.erobillard.amiral.dl.entities;

import be.erobillard.amiral.dl.enums.Permission;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity @Table(name = "space")
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = false, of = { "id" }) @ToString(of = {"id", "name"})
public class Space extends BaseEntity {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User owner;

    @Getter @Setter
    @Column(nullable = false)
    private String name;

    @Getter
    @OneToMany(mappedBy = "space",
            cascade = { CascadeType.PERSIST, CascadeType.REMOVE },
            orphanRemoval = true)
    @OrderBy("createdAt")
    private Set<Membership> members = new HashSet<>();

    public Space(User owner, String name) {
        this.owner = owner;
        this.name = name;
    }

    public boolean addMember(User user, Set<Permission> permissions) {
        if (members.stream()
                .anyMatch((membership -> membership.getUser().equals(user))))
            throw new RuntimeException("Already added.");

        return members.add(new Membership(this, user, permissions));
    }

    public boolean removeMember(User user) {
        if (owner.equals(user))
            throw new RuntimeException("Owner can't be removed from his-her own space.");

        return members.removeIf(membership -> membership.getUser().equals(user));
    }

}
