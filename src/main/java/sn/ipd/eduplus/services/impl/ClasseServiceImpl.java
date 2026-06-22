package sn.ipd.eduplus.services.impl;

import org.springframework.stereotype.Service;
import sn.ipd.eduplus.dtos.ClasseRequest;
import sn.ipd.eduplus.entities.Classe;
import sn.ipd.eduplus.entities.Filiere;
import sn.ipd.eduplus.repositories.ClasseRepository;
import sn.ipd.eduplus.repositories.FiliereRepository;
import sn.ipd.eduplus.services.ClasseService;

import java.util.List;

@Service
public class ClasseServiceImpl implements ClasseService {

    private final ClasseRepository classeRepository;
    private final FiliereRepository filiereRepository;

    public ClasseServiceImpl(ClasseRepository classeRepository, FiliereRepository filiereRepository) {
        this.classeRepository = classeRepository;
        this.filiereRepository = filiereRepository;
    }

    @Override
    public Classe createClasse(ClasseRequest request) {
        if (classeRepository.findByNom(request.getNom()).isPresent()) {
            throw new RuntimeException("Erreur : Une classe avec ce nom existe déjà !");
        }
        Filiere filiere = filiereRepository.findById(request.getFiliereId())
                .orElseThrow(() -> new RuntimeException("Filière non trouvée avec l'ID : " + request.getFiliereId()));

        Classe classe = new Classe();
        classe.setNom(request.getNom());
        classe.setFiliere(filiere);
        return classeRepository.save(classe);
    }

    @Override
    public List<Classe> getAllClasses() {
        return classeRepository.findAll();
    }

    @Override
    public Classe getClasseById(Long id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur : Classe non trouvée avec l'ID : " + id));
    }

    @Override
    public Classe updateClasse(Long id, ClasseRequest request) {
        Classe classe = getClasseById(id);
        Filiere filiere = filiereRepository.findById(request.getFiliereId())
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        classe.setNom(request.getNom());
        classe.setFiliere(filiere);
        return classeRepository.save(classe);
    }

    @Override
    public void deleteClasse(Long id) {
        Classe classe = getClasseById(id);
        classeRepository.delete(classe);
    }
}