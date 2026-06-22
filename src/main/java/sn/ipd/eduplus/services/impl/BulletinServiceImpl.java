package sn.ipd.eduplus.services.impl;

import org.springframework.stereotype.Service;
import sn.ipd.eduplus.dtos.BulletinResponse;
import sn.ipd.eduplus.entities.Etudiant;
import sn.ipd.eduplus.entities.Note;
import sn.ipd.eduplus.repositories.EtudiantRepository;
import sn.ipd.eduplus.repositories.NoteRepository;
import sn.ipd.eduplus.services.BulletinService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BulletinServiceImpl implements BulletinService {

    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;

    public BulletinServiceImpl(NoteRepository noteRepository, EtudiantRepository etudiantRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    public BulletinResponse genererBulletin(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Erreur : Étudiant introuvable !"));

        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);
        if (notes.isEmpty()) {
            throw new RuntimeException("Erreur : Cet étudiant n'a encore aucune note enregistrée !");
        }

        // 1. Calculer la moyenne pour chaque matière (en prenant en compte les coefficients)
        Map<String, List<Note>> notesParMatiere = notes.stream()
                .collect(Collectors.groupingBy(Note::getMatiere));

        Map<String, Double> moyennesParMatiere = notesParMatiere.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> {
                            double sommeNotesCoeff = entry.getValue().stream()
                                    .mapToDouble(n -> n.getValeur() * n.getCoefficient()).sum();
                            double sommeCoeff = entry.getValue().stream()
                                    .mapToDouble(Note::getCoefficient).sum();
                            return sommeCoeff == 0 ? 0.0 : Math.round((sommeNotesCoeff / sommeCoeff) * 100.0) / 100.0;
                        }
                ));

        // 2. Calculer la moyenne générale globale
        double sommeTotaleNotesCoeff = notes.stream().mapToDouble(n -> n.getValeur() * n.getCoefficient()).sum();
        double sommeTotaleCoeff = notes.stream().mapToDouble(Note::getCoefficient).sum();
        double moyenneGenerale = sommeTotaleCoeff == 0 ? 0.0 : Math.round((sommeTotaleNotesCoeff / sommeTotaleCoeff) * 100.0) / 100.0;

        // 3. Remplir le DTO de réponse
        BulletinResponse bulletin = new BulletinResponse();
        bulletin.setNomEtudiant(etudiant.getUser().getNom());
        bulletin.setPrenomEtudiant(etudiant.getUser().getPrenom());
        bulletin.setMatricule(etudiant.getMatricule());
        bulletin.setClasse(etudiant.getClasse().getNom());
        bulletin.setMoyennesParMatiere(moyennesParMatiere);
        bulletin.setMoyenneGenerale(moyenneGenerale);

        return bulletin;
    }
}