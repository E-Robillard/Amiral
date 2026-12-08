package be.erobillard.amiral.dl.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity @Table(name = "users")
@NoArgsConstructor @AllArgsConstructor
public class User implements UserDetails {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Getter @Setter
    @Column(unique = true, nullable = false)
    String email;

    @Getter @Setter
    @Column(nullable = false)
    String password;

    @Getter @Setter
    @Column(nullable = false)
    String firstname;

    @Getter @Setter
    LocalDate birthdate;

    @ManyToMany(fetch = FetchType.LAZY)
    Set<Space> spaces = new HashSet<>();

    @Getter @Setter
    @Column(nullable = false)
    private int tokenVersion = 0;

    public User(String email, String password, String firstname, LocalDate birthdate) {
        this.email = email;
        this.password = password;
        this.firstname = firstname;
        this.birthdate = birthdate;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    public Set<Space> getSpaces() {
        return new HashSet<>(spaces);
    }

    public void addSpace(Space space) {
        this.spaces.add(space);
    }

    public void leaveSpace(Space space) {
        this.spaces.remove(space);
    }
}