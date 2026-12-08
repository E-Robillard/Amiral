package be.erobillard.amiral.dl.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity @Table(name = "space")
@NoArgsConstructor @AllArgsConstructor
public class Space {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Getter
    @Column(nullable = false, updatable = false)
    UUID uuid = UUID.randomUUID();

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    User owner;

    @Getter @Setter
    @Column(nullable = false)
    String name;

}
