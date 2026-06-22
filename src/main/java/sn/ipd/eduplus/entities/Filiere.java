package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "filieres")
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom; // Exemple: "Génie Logiciel" ou "Réseaux et Sécurité"

    private String description;

    // Une filière contient plusieurs classes (L1, L2, L3 GL...)
    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private List<Classe> classes;

    // Constructeurs
    public Filiere() {}

    public Filiere(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}