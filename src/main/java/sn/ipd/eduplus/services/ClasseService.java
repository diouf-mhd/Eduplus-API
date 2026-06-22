package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.ClasseRequest; // Import important
import sn.ipd.eduplus.entities.Classe;
import java.util.List;

public interface ClasseService {
    // On passe le DTO ici au lieu de l'entité
    Classe createClasse(ClasseRequest classeRequest);

    List<Classe> getAllClasses();
    Classe getClasseById(Long id);

    // Pour l'update, tu pourras aussi utiliser ClasseRequest si tu le souhaites
    Classe updateClasse(Long id, ClasseRequest classeDetails);

    void deleteClasse(Long id);
}