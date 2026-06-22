package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor // Requis par JPA
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    // Ajoute manuellement ce constructeur simple pour garantir qu'il soit reconnu
    public Role(String name) {
        this.name = name;
    }
}