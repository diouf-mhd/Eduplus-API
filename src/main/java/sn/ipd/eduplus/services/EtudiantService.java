package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.EtudiantRequest;
import sn.ipd.eduplus.entities.Etudiant;
import java.util.List;

public interface EtudiantService {
    Etudiant createEtudiant(EtudiantRequest request);
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantById(Long id);
    Etudiant updateEtudiant(Long id, EtudiantRequest request); // 👈 Doit être identique à l'implémentation
    void deleteEtudiant(Long id);
}