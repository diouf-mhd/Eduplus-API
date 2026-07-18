package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.BulletinResponse;
import sn.ipd.eduplus.services.BulletinService;

import java.util.List;

@RestController
@RequestMapping("/api/bulletins")
public class BulletinController {

    private final BulletinService bulletinService;

    public BulletinController(BulletinService bulletinService) {
        this.bulletinService = bulletinService;
    }

    /**
     * Liste tous les bulletins disponibles.
     * URL : GET /api/bulletins
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ENSEIGNANT')")
    public ResponseEntity<?> listeBulletins() {
        try {
            // Assure-toi que cette méthode existe dans ton BulletinService
            List<BulletinResponse> bulletins = bulletinService.tousLesBulletins();
            return ResponseEntity.ok(bulletins);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la récupération des bulletins : " + e.getMessage());
        }
    }

    /**
     * Génère le bulletin d'un étudiant spécifique.
     * URL : GET /api/bulletins/etudiant/{etudiantId}
     */
    @GetMapping("/etudiant/{etudiantId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getBulletinByEtudiant(@PathVariable Long etudiantId) {
        try {
            BulletinResponse bulletin = bulletinService.genererBulletin(etudiantId);
            return ResponseEntity.ok(bulletin);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}