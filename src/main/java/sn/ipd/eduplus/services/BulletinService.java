package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.BulletinResponse;

public interface BulletinService {
    BulletinResponse genererBulletin(Long etudiantId);
}