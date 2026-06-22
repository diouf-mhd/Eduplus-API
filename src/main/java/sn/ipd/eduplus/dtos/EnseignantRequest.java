package sn.ipd.eduplus.dtos;

import lombok.Data;

@Data
public class EnseignantRequest {
    private String prenom;
    private String nom;
    private String email;
    private String password;
    private String telephone;
    private String specialite; // Ex: "Réseaux & Sécurité", "Développement Web"
}