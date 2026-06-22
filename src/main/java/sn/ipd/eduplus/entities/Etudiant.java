package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "etudiants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matricule", nullable = false, unique = true)
    private String matricule;

    @Column(name = "telephone")
    private String telephone;

    // Liaison forte avec le compte utilisateur global (Nom, Prenom, Email, Password)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // Plusieurs étudiants appartiennent à une seule classe
    @ManyToOne
    @JoinColumn(name = "classe_id")
    private Classe classe;
}