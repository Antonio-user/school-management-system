package controller;

import model.Cours;
import model.dao.CoursDAO;
import java.util.List;

public class CoursController {
    private CoursDAO coursDAO;
    
    public CoursController() {
        coursDAO = new CoursDAO();
    }
    
    public boolean ajouterCours(Cours cours) {
        return coursDAO.ajouter(cours);
    }
    
    public boolean modifierCours(Cours cours) {
        return coursDAO.modifier(cours);
    }
    
    public boolean supprimerCours(int idCours) {
        return coursDAO.supprimer(idCours);
    }
    
    public Cours getCoursParId(int idCours) {
        return coursDAO.trouverParId(idCours);
    }
    
    public List<Cours> getTousLesCours() {
        return coursDAO.listerTous();
    }
}
