package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "classes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Classe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom; // ex: L3-Réseaux, M1-Cybersecurite

    // 🔄 ON REMPLACE LE STRING PAR UNE VRAIE RELATION VERS L'ENTITÉ FILIERE
    @ManyToOne
    @JoinColumn(name = "filiere_id", nullable = false)
    private Filiere filiere;
}