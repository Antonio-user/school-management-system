package controller;

import model.Absence;
import model.dao.AbsenceDAO;
import java.util.List;

public class AbsenceController {
    private AbsenceDAO absenceDAO;
    
    public AbsenceController() {
        absenceDAO = new AbsenceDAO();
    }
    
    public boolean ajouterAbsence(Absence absence) {
        return absenceDAO.ajouter(absence);
    }
    
    public boolean modifierAbsence(Absence absence) {
        return absenceDAO.modifier(absence);
    }
    
    public boolean supprimerAbsence(int idAbsence) {
        return absenceDAO.supprimer(idAbsence);
    }
    
    public Absence getAbsenceParId(int idAbsence) {
        return absenceDAO.trouverParId(idAbsence);
    }
    
    public List<Absence> getTousLesAbsences() {
        return absenceDAO.listerTous();
    }
}
