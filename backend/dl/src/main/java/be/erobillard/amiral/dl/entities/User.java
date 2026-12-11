package be.erobillard.amiral.dl.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity @Table(name = "users")
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(callSuper = false) @ToString
public class User extends BaseEntity implements UserDetails {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter @Setter
    @Column(unique = true, nullable = false)
    private String email;

    @Getter @Setter
    @Column(nullable = false)
    private String password;

    @Getter @Setter
    @Column(nullable = false)
    private String firstname;

    @Getter @Setter
    private LocalDate birthdate;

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

}