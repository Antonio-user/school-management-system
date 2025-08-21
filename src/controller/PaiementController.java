package controller;

import model.Paiement;
import model.dao.PaiementDAO;
import java.util.List;

public class PaiementController {
    
    private PaiementDAO paiementDAO;
    
    public PaiementController() {
        paiementDAO = new PaiementDAO();
    }
    
    public boolean ajouterPaiement(Paiement paiement) {
        return paiementDAO.ajouter(paiement);
    }
    
    public boolean modifierPaiement(Paiement paiement) {
        return paiementDAO.modifier(paiement);
    }
    
    public boolean supprimerPaiement(int idPaiement) {
        return paiementDAO.supprimer(idPaiement);
    }
    
    public Paiement getPaiementParId(int idPaiement) {
        return paiementDAO.trouverParId(idPaiement);
    }
    
    public List<Paiement> getTousLesPaiements() {
        return paiementDAO.listerTous();
    }
    
}
