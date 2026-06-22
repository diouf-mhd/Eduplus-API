package sn.ipd.eduplus.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.ipd.eduplus.entities.Enseignant;

@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    // JpaRepository nous donne déjà gratuitement toutes les méthodes : save(), findAll(), findById(), delete()
}