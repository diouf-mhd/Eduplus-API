package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.NoteRequest;
import sn.ipd.eduplus.entities.Note;
import java.util.List;

public interface NoteService {
    Note addNote(NoteRequest request);
    List<Note> getNotesByEtudiant(Long etudiantId);
    List<Note> getAllNotes();
    void deleteNote(Long id);
}