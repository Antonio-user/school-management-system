package controller;

import java.util.List;
import model.Note;
import model.dao.NoteDAO;

public class NoteController {
    
    private NoteDAO noteDAO;
    
    public NoteController() {
        noteDAO = new NoteDAO();
    }
    
    public boolean ajouterNote(Note notes) {
        return noteDAO.ajouter(notes);
    }
    
    public boolean modifierNote(Note notes) {
        return noteDAO.modifier(notes);
    }
    
    public boolean supprimerNote(int idNote) {
        return noteDAO.supprimer(idNote);
    }
    
    public Note getNoteParId(int idNote) {
        return noteDAO.trouverParId(idNote);
    }
    
    public List<Note> getTousLesNotes() {
        return noteDAO.listerTous();
    }
    
}
