package controller;

import model.Enseignant;
import model.dao.EnseignantDAO;
import java.util.List;

public class EnseignantController {
    private EnseignantDAO enseignantDAO;
    
    public EnseignantController() {
        enseignantDAO = new EnseignantDAO();
    }
    
    public boolean ajouterEnseignant(Enseignant enseignant) {
        return enseignantDAO.ajouter(enseignant);
    }
    
    public boolean modifierEnseignant(Enseignant enseignant) {
        return enseignantDAO.modifier(enseignant);
    }
    
    public boolean supprimerEnseignant(int idEnseignant) {
        return enseignantDAO.supprimer(idEnseignant);
    }
    
    public Enseignant getEnseignantParId(int idEnseignant) {
        return enseignantDAO.trouverParId(idEnseignant);
    }
    
    public List<Enseignant> getTousLesEnseignants() {
        return enseignantDAO.listerTous();
    }
}
