package sn.ipd.eduplus.services.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import sn.ipd.eduplus.dtos.RegisterRequest;
import sn.ipd.eduplus.entities.Role;
import sn.ipd.eduplus.entities.User;
import sn.ipd.eduplus.repositories.RoleRepository;
import sn.ipd.eduplus.repositories.UserRepository;
import sn.ipd.eduplus.services.UserService;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Erreur : Cet email est déjà utilisé !");
        }

        User user = new User();
        user.setNom(registerRequest.getNom());
        user.setPrenom(registerRequest.getPrenom());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        Set<String> strRoles = registerRequest.getRoles();
        Set<Role> roles = new HashSet<>();

        // CORRECTION : On cherche les rôles SANS le préfixe "ROLE_"
        // car c'est ce qui est en base de données.
        if (strRoles == null || strRoles.isEmpty()) {
            Role etudiantRole = roleRepository.findByName("ETUDIANT")
                    .orElseThrow(() -> new RuntimeException("Erreur : Le rôle ETUDIANT n'existe pas en base."));
            roles.add(etudiantRole);
        } else {
            strRoles.forEach(role -> {
                String roleName = role.toUpperCase();
                // On cherche exactement le nom stocké en base : ADMIN, ENSEIGNANT, ETUDIANT
                Role r = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new RuntimeException("Erreur : Le rôle " + roleName + " n'existe pas en base."));
                roles.add(r);
            });
        }

        user.setRoles(roles);
        return userRepository.save(user);
    }
}