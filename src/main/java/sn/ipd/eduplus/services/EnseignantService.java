package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.EnseignantRequest;
import sn.ipd.eduplus.entities.Enseignant;
import java.util.List;

public interface EnseignantService {
    Enseignant createEnseignant(EnseignantRequest request);
    List<Enseignant> getAllEnseignants();
    Enseignant getEnseignantById(Long id);
    Enseignant updateEnseignant(Long id, EnseignantRequest request); // 🔄 Modifier
    void deleteEnseignant(Long id); // ❌ Supprimer
}