package sn.ipd.eduplus;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sn.ipd.eduplus.entities.Role;
import sn.ipd.eduplus.repositories.RoleRepository;

@SpringBootApplication
public class EduplusApplication {

    public static void main(String[] args) {
        SpringApplication.run(EduplusApplication.class, args);
    }
    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {
            // Vérifie avec les noms complets utilisés dans ton code de sécurité
            if (roleRepository.findByName("ROLE_ETUDIANT").isEmpty()) {
                roleRepository.save(new Role("ROLE_ADMIN"));
                roleRepository.save(new Role("ROLE_ENSEIGNANT"));
                roleRepository.save(new Role("ROLE_ETUDIANT"));
                System.out.println("DEBUG - Rôles insérés avec succès !");
            }
        };
    }
}