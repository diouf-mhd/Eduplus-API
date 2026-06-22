package sn.ipd.eduplus.services.impl; // 👈 AJOUTE CETTE LIGNE TOUT EN HAUT
// import sn.ipd.eduplus.repositories.EnseignantRepository; // 👈 AJOUTE CETTE LIGNE
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.ipd.eduplus.dtos.EnseignantRequest;
import sn.ipd.eduplus.entities.Enseignant;
import sn.ipd.eduplus.entities.Role;
import sn.ipd.eduplus.entities.User;
import sn.ipd.eduplus.repositories.EnseignantRepository;
import sn.ipd.eduplus.repositories.RoleRepository;
import sn.ipd.eduplus.repositories.UserRepository;
import sn.ipd.eduplus.services.EnseignantService;

import java.util.Collections;
import java.util.List;

@Service
public class EnseignantServiceImpl implements EnseignantService {

    private final EnseignantRepository enseignantRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public EnseignantServiceImpl(EnseignantRepository enseignantRepository, UserRepository userRepository,
                                 RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder) {
        this.enseignantRepository = enseignantRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Enseignant createEnseignant(EnseignantRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Erreur : Cet email est déjà utilisé !");
        }

        Role enseignantRole = roleRepository.findByName("ROLE_ENSEIGNANT")
                .orElseThrow(() -> new RuntimeException("Erreur : Le rôle ROLE_ENSEIGNANT n'est pas initialisé en base !"));

        User user = new User();
        user.setPrenom(request.getPrenom());
        user.setNom(request.getNom());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Collections.singleton(enseignantRole));

        Enseignant enseignant = new Enseignant();
        enseignant.setSpecialite(request.getSpecialite());
        enseignant.setTelephone(request.getTelephone());
        enseignant.setUser(user);

        return enseignantRepository.save(enseignant);
    }

    @Override
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }

    @Override
    public Enseignant getEnseignantById(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur : Enseignant introuvable avec l'ID : " + id));
    }

    @Override
    @Transactional
    public Enseignant updateEnseignant(Long id, EnseignantRequest request) {
        Enseignant enseignant = getEnseignantById(id);
        User user = enseignant.getUser();

        // Mettre à jour les infos de l'utilisateur lié
        user.setPrenom(request.getPrenom());
        user.setNom(request.getNom());
        user.setEmail(request.getEmail());
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        // Mettre à jour les infos spécifiques à l'enseignant
        enseignant.setSpecialite(request.getSpecialite());
        enseignant.setTelephone(request.getTelephone());

        return enseignantRepository.save(enseignant);
    }

    @Override
    @Transactional
    public void deleteEnseignant(Long id) {
        Enseignant enseignant = getEnseignantById(id);
        enseignantRepository.delete(enseignant); // Supprime l'enseignant et son User grâce au CascadeType.ALL
    }
}