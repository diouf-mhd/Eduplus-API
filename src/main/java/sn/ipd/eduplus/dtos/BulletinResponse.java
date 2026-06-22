package sn.ipd.eduplus.dtos;

import java.util.List;
import java.util.Map;

public class BulletinResponse {
    private String nomEtudiant;
    private String prenomEtudiant;
    private String matricule;
    private String classe;
    private Map<String, Double> moyennesParMatiere; // ex: {"Java": 14.5, "Réseaux": 12.0}
    private Double moyenneGenerale;

    // Constructeur
    public BulletinResponse() {}

    // Getters et Setters
    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nomEtudiant) { this.nomEtudiant = nomEtudiant; }

    public String getPrenomEtudiant() { return prenomEtudiant; }
    public void setPrenomEtudiant(String prenomEtudiant) { this.prenomEtudiant = prenomEtudiant; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public Map<String, Double> getMoyennesParMatiere() { return moyennesParMatiere; }
    public void setMoyennesParMatiere(Map<String, Double> moyennesParMatiere) { this.moyennesParMatiere = moyennesParMatiere; }

    public Double getMoyenneGenerale() { return moyenneGenerale; }
    public void setMoyenneGenerale(Double moyenneGenerale) { this.moyenneGenerale = moyenneGenerale; }
}