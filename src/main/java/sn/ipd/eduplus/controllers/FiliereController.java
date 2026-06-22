package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.FiliereRequest;
import sn.ipd.eduplus.entities.Filiere;
import sn.ipd.eduplus.services.FiliereService;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    // 1. CRÉER UNE FILIÈRE
    @PostMapping
    public ResponseEntity<?> createFiliere(@RequestBody FiliereRequest request) {
        try {
            Filiere newFiliere = filiereService.createFiliere(request);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Filière créée avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", newFiliere);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2. TOUT LISTER
    @GetMapping
    public ResponseEntity<List<Filiere>> getAllFilieres() {
        return ResponseEntity.ok(filiereService.getAllFilieres());
    }

    // 3. TROUVER PAR ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getFiliereById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(filiereService.getFiliereById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. MODIFIER UNE FILIÈRE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFiliere(@PathVariable Long id, @RequestBody FiliereRequest request) {
        try {
            Filiere updatedFiliere = filiereService.updateFiliere(id, request);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Filière mise à jour avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", updatedFiliere);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 5. SUPPRIMER UNE FILIÈRE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFiliere(@PathVariable Long id) {
        try {
            filiereService.deleteFiliere(id);
            return ResponseEntity.ok("Filière supprimée avec succès !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}