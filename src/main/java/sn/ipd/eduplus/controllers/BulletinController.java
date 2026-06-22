package sn.ipd.eduplus.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.ipd.eduplus.dtos.BulletinResponse;
import sn.ipd.eduplus.services.BulletinService;

@RestController
@RequestMapping("/api/bulletins")
public class BulletinController {

    private final BulletinService bulletinService;

    public BulletinController(BulletinService bulletinService) {
        this.bulletinService = bulletinService;
    }

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<?> getBulletinByEtudiant(@PathVariable Long etudiantId) {
        try {
            BulletinResponse bulletin = bulletinService.genererBulletin(etudiantId);
            return ResponseEntity.ok(bulletin);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}