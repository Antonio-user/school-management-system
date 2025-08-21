package controller;

import model.dao.EtudiantDAO;
import model.Etudiant;
import java.util.List;

public class EtudiantController {
    
    private EtudiantDAO etudiantDAO;
    
    public EtudiantController() {
        etudiantDAO = new EtudiantDAO();
    }
    
    public boolean ajouterEtudiant(Etudiant etudiant) {
        return etudiantDAO.ajouter(etudiant);
    }
    
    public boolean modifierEtudiant(Etudiant etudiant) {
        return etudiantDAO.modifier(etudiant);
    }
    
    public boolean supprimerEtudiant(int idEtudiant) {
        return etudiantDAO.supprimer(idEtudiant);
    }
    
    public Etudiant getEtudiantParId(int idEtudiant) {
        return etudiantDAO.trouverParId(idEtudiant);
    }
    
    public List<Etudiant> getTousLesEtudiants() {
        return etudiantDAO.listerTous();
    }
    
}
