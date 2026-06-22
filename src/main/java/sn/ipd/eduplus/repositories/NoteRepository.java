package sn.ipd.eduplus.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.ipd.eduplus.entities.Note;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    // Permet de récupérer toutes les notes d'un étudiant pour calculer sa moyenne
    List<Note> findByEtudiantId(Long etudiantId);
}