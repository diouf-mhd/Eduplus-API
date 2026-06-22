package sn.ipd.eduplus.dtos;

import lombok.*;
import java.util.Set;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private Set<String> roles; // Permet de passer "ADMIN", "ETUDIANT" ou "ENSEIGNANT"
}