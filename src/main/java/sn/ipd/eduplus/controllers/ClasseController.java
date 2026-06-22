package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.ClasseRequest; // 👈 Importe le DTO
import sn.ipd.eduplus.entities.Classe;
import sn.ipd.eduplus.services.ClasseService;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
public class ClasseController {

    private final ClasseService classeService;

    public ClasseController(ClasseService classeService) {
        this.classeService = classeService;
    }

    // 1. Créer une nouvelle classe (utilise ClasseRequest)
    @PostMapping
    public ResponseEntity<?> createClasse(@RequestBody ClasseRequest request) { // 👈 Change Classe par ClasseRequest
        try {
            Classe newClasse = classeService.createClasse(request);
            return ResponseEntity.ok(newClasse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. Récupérer toutes les classes (reste identique)
    @GetMapping
    public ResponseEntity<List<Classe>> getAllClasses() {
        return ResponseEntity.ok(classeService.getAllClasses());
    }

    // 3. Récupérer une classe par son ID (reste identique)
    @GetMapping("/{id}")
    public ResponseEntity<?> getClasseById(@PathVariable Long id) {
        try {
            Classe classe = classeService.getClasseById(id);
            return ResponseEntity.ok(classe);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. Modifier une classe (utilise ClasseRequest)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateClasse(@PathVariable Long id, @RequestBody ClasseRequest request) { // 👈 Change Classe par ClasseRequest
        try {
            Classe updatedClasse = classeService.updateClasse(id, request);
            return ResponseEntity.ok(updatedClasse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. Supprimer une classe (reste identique)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClasse(@PathVariable Long id) {
        try {
            classeService.deleteClasse(id);
            return ResponseEntity.ok("Classe supprimée avec succès !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}