package sn.ipd.eduplus.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Génère automatiquement Getter, Setter, toString, Equals, HashCode
@NoArgsConstructor // Constructeur vide obligatoire pour la désérialisation JSON
@AllArgsConstructor // Constructeur avec tous les arguments
public class ClasseRequest {
    private String nom;
    private Long filiereId;
}