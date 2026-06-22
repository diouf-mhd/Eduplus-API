package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.EnseignantRequest;
import sn.ipd.eduplus.entities.Enseignant;
import sn.ipd.eduplus.services.EnseignantService;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/enseignants")
public class EnseignantController {

    private final EnseignantService enseignantService;

    public EnseignantController(EnseignantService enseignantService) {
        this.enseignantService = enseignantService;
    }

    @PostMapping
    public ResponseEntity<?> createEnseignant(@RequestBody EnseignantRequest request) {
        try {
            Enseignant newEnseignant = enseignantService.createEnseignant(request);
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Espace Admin accessible : Enseignant créé avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", newEnseignant);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Enseignant>> getAllEnseignants() {
        return ResponseEntity.ok(enseignantService.getAllEnseignants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEnseignantById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(enseignantService.getEnseignantById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}") // 🔄 MODIFIER
    public ResponseEntity<?> updateEnseignant(@PathVariable Long id, @RequestBody EnseignantRequest request) {
        try {
            Enseignant updated = enseignantService.updateEnseignant(id, request);
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Enseignant mis à jour avec succès !");
            response.put("donnees", updated);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}") // ❌ SUPPRIMER
    public ResponseEntity<?> deleteEnseignant(@PathVariable Long id) {
        try {
            enseignantService.deleteEnseignant(id);
            return ResponseEntity.ok("Enseignant supprimé avec succès !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}