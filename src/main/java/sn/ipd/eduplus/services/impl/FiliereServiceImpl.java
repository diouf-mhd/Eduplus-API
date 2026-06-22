package sn.ipd.eduplus.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.ipd.eduplus.dtos.FiliereRequest;
import sn.ipd.eduplus.entities.Filiere;
import sn.ipd.eduplus.repositories.FiliereRepository;
import sn.ipd.eduplus.services.FiliereService;

import java.util.List;

@Service
public class FiliereServiceImpl implements FiliereService {

    private final FiliereRepository filiereRepository;

    public FiliereServiceImpl(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    @Override
    @Transactional
    public Filiere createFiliere(FiliereRequest request) {
        if (filiereRepository.findByNom(request.getNom()).isPresent()) {
            throw new RuntimeException("Erreur : Cette filière existe déjà !");
        }
        Filiere filiere = new Filiere(request.getNom(), request.getDescription());
        return filiereRepository.save(filiere);
    }

    @Override
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    @Override
    public Filiere getFiliereById(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur : Filière introuvable avec l'ID : " + id));
    }

    @Override
    @Transactional
    public Filiere updateFiliere(Long id, FiliereRequest request) {
        Filiere filiere = getFiliereById(id);
        filiere.setNom(request.getNom());
        filiere.setDescription(request.getDescription());
        return filiereRepository.save(filiere);
    }

    @Override
    @Transactional
    public void deleteFiliere(Long id) {
        Filiere filiere = getFiliereById(id);
        filiereRepository.delete(filiere);
    }
}