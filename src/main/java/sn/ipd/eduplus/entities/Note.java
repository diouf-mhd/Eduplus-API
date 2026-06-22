package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double valeur; // La note elle-même (ex: 15.5)

    @Column(nullable = false)
    private Double coefficient; // Le coeff de la matière ou du devoir (ex: 2.0)

    @Column(nullable = false)
    private String matiere; // Le nom de la matière (ex: "Java", "Réseaux")

    private String typeEvaluation; // ex: "Devoir", "Examen"

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "enseignant_id", nullable = false)
    private Enseignant enseignant; // Le prof qui a mis la note
}