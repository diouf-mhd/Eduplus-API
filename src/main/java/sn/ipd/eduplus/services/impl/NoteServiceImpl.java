package sn.ipd.eduplus.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.ipd.eduplus.dtos.NoteRequest;
import sn.ipd.eduplus.entities.Enseignant;
import sn.ipd.eduplus.entities.Etudiant;
import sn.ipd.eduplus.entities.Note;
import sn.ipd.eduplus.repositories.EnseignantRepository;
import sn.ipd.eduplus.repositories.EtudiantRepository;
import sn.ipd.eduplus.repositories.NoteRepository;
import sn.ipd.eduplus.services.NoteService;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;

    public NoteServiceImpl(NoteRepository noteRepository, EtudiantRepository etudiantRepository, EnseignantRepository enseignantRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
        this.enseignantRepository = enseignantRepository;
    }

    @Override
    @Transactional
    public Note addNote(NoteRequest request) {
        if (request.getValeur() < 0 || request.getValeur() > 20) {
            throw new RuntimeException("Erreur : La note doit être comprise entre 0 et 20 !");
        }

        Etudiant etudiant = etudiantRepository.findById(request.getEtudiantId())
                .orElseThrow(() -> new RuntimeException("Erreur : Étudiant introuvable !"));

        Enseignant enseignant = enseignantRepository.findById(request.getEnseignantId())
                .orElseThrow(() -> new RuntimeException("Erreur : Enseignant introuvable !"));

        Note note = new Note();
        note.setValeur(request.getValeur());
        note.setCoefficient(request.getCoefficient());
        note.setMatiere(request.getMatiere());
        note.setTypeEvaluation(request.getTypeEvaluation());
        note.setEtudiant(etudiant);
        note.setEnseignant(enseignant);

        return noteRepository.save(note);
    }

    @Override
    public List<Note> getNotesByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    @Override
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteNote(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur : Note introuvable !"));
        noteRepository.delete(note);
    }
}