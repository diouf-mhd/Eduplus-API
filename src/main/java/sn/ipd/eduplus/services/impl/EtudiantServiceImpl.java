package sn.ipd.eduplus.services.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.ipd.eduplus.dtos.EtudiantRequest;
import sn.ipd.eduplus.entities.Classe;
import sn.ipd.eduplus.entities.Etudiant;
import sn.ipd.eduplus.entities.Role;
import sn.ipd.eduplus.entities.User;
import sn.ipd.eduplus.repositories.ClasseRepository;
import sn.ipd.eduplus.repositories.EtudiantRepository;
import sn.ipd.eduplus.repositories.RoleRepository;
import sn.ipd.eduplus.repositories.UserRepository;
import sn.ipd.eduplus.services.EtudiantService;

import java.util.Collections;
import java.util.List;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final UserRepository userRepository;
    private final ClasseRepository classeRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public EtudiantServiceImpl(EtudiantRepository etudiantRepository, UserRepository userRepository,
                               ClasseRepository classeRepository, RoleRepository roleRepository,
                               BCryptPasswordEncoder passwordEncoder) {
        this.etudiantRepository = etudiantRepository;
        this.userRepository = userRepository;
        this.classeRepository = classeRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Etudiant createEtudiant(EtudiantRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Erreur : Cet email est déjà utilisé !");
        }
        if (etudiantRepository.findByMatricule(request.getMatricule()).isPresent()) {
            throw new RuntimeException("Erreur : Ce matricule existe déjà !");
        }

        Classe classe = classeRepository.findById(request.getClasseId())
                .orElseThrow(() -> new RuntimeException("Erreur : Classe introuvable avec l'ID : " + request.getClasseId()));

        Role etudiantRole = roleRepository.findByName("ROLE_ETUDIANT")
                .orElseThrow(() -> new RuntimeException("Erreur : Le rôle ROLE_ETUDIANT n'est pas initialisé en base !"));

        User user = new User();
        user.setPrenom(request.getPrenom());
        user.setNom(request.getNom());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Collections.singleton(etudiantRole));

        Etudiant etudiant = new Etudiant();
        etudiant.setMatricule(request.getMatricule());
        etudiant.setTelephone(request.getTelephone());
        etudiant.setClasse(classe);
        etudiant.setUser(user);

        return etudiantRepository.save(etudiant);
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant getEtudiantById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur : Étudiant introuvable avec l'ID : " + id));
    }

    @Override
    @Transactional
    public Etudiant updateEtudiant(Long id, EtudiantRequest request) {
        if (id == null) {
            throw new RuntimeException("Erreur : L'ID fourni est invalide.");
        }

        Etudiant etudiant = getEtudiantById(id);
        User user = etudiant.getUser();

        user.setPrenom(request.getPrenom());
        user.setNom(request.getNom());
        user.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        etudiant.setMatricule(request.getMatricule());
        etudiant.setTelephone(request.getTelephone());

        if (request.getClasseId() != null) {
            Classe classe = classeRepository.findById(request.getClasseId())
                    .orElseThrow(() -> new RuntimeException("Erreur : Classe introuvable avec l'ID : " + request.getClasseId()));
            etudiant.setClasse(classe);
        }

        return etudiantRepository.save(etudiant);
    }

    @Override
    @Transactional
    public void deleteEtudiant(Long id) {
        Etudiant etudiant = getEtudiantById(id);
        etudiantRepository.delete(etudiant);
    }
}