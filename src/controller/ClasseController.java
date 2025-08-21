package controller;

import model.Classe;
import model.dao.ClasseDAO;
import java.util.List;

public class ClasseController {
    private ClasseDAO classeDAO;
    
    public ClasseController() {
        classeDAO = new ClasseDAO();
    }
    
    public boolean ajouterClasse(Classe classes) {
        return classeDAO.ajouter(classes);
    }
    
    public boolean modifierClasse(Classe classes) {
        return classeDAO.modifier(classes);
    }
    
    public boolean supprimerClasse(int idClasse) {
        return classeDAO.supprimer(idClasse);
    }
    
    public Classe getClasseParId(int idClasse) {
        return classeDAO.trouverParId(idClasse);
    }
    
    public List<Classe> getTousLesClasses() {
        return classeDAO.listerTous();
    }
}
