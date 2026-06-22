package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.FiliereRequest;
import sn.ipd.eduplus.entities.Filiere;
import java.util.List;

public interface FiliereService {
    Filiere createFiliere(FiliereRequest request);
    List<Filiere> getAllFilieres();
    Filiere getFiliereById(Long id);
    Filiere updateFiliere(Long id, FiliereRequest request);
    void deleteFiliere(Long id);
}