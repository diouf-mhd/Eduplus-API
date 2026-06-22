package sn.ipd.eduplus.dtos; // 👈 Rajoute le 's' ici
import lombok.Data;

@Data
public class EtudiantRequest {
    private String prenom;
    private String nom;
    private String email;
    private String password;
    private String matricule;
    private String telephone;
    private Long classeId; // L'ID de la classe à laquelle on l'associe (ex: 1)
}