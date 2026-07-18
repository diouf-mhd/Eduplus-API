package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.BulletinResponse;
import java.util.List;

public interface BulletinService {
    BulletinResponse genererBulletin(Long etudiantId);
    List<BulletinResponse> tousLesBulletins(); // Ajoute cette ligne
}