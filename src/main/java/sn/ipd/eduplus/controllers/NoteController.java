package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.NoteRequest;
import sn.ipd.eduplus.entities.Note;
import sn.ipd.eduplus.services.NoteService;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // 1. AJOUTER UNE NOTE
    @PostMapping
    public ResponseEntity<?> addNote(@RequestBody NoteRequest request) {
        try {
            Note newNote = noteService.addNote(request);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Note enregistrée avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", newNote);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. RÉCUPÉRER LES NOTES D'UN ÉTUDIANT (Correction de la syntaxe ici 🚀)
    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<Note>> getNotesByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteService.getNotesByEtudiant(etudiantId));
    }

    // 3. TOUT LISTER
    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    // 4. SUPPRIMER UNE NOTE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id) {
        try {
            noteService.deleteNote(id);
            return ResponseEntity.ok("Note supprimée avec succès !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}