package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.EtudiantRequest;
import sn.ipd.eduplus.entities.Etudiant;
import sn.ipd.eduplus.services.EtudiantService;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @PostMapping
    public ResponseEntity<?> createEtudiant(@RequestBody EtudiantRequest request) {
        try {
            Etudiant newEtudiant = etudiantService.createEtudiant(request);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Espace Admin accessible : Étudiant créé et lié avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", newEtudiant);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> getAllEtudiants() {
        return ResponseEntity.ok(etudiantService.getAllEtudiants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEtudiantById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(etudiantService.getEtudiantById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔄 MÉTHODE MODIFIER ENFIN AJOUTÉE !
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEtudiant(@PathVariable Long id, @RequestBody EtudiantRequest request) {
        try {
            Etudiant updatedEtudiant = etudiantService.updateEtudiant(id, request);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("message", "Étudiant mis à jour avec succès !");
            response.put("statut", "SUCCESS");
            response.put("donnees", updatedEtudiant);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEtudiant(@PathVariable Long id) {
        try {
            etudiantService.deleteEtudiant(id);
            return ResponseEntity.ok("Étudiant supprimé avec succès !");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}