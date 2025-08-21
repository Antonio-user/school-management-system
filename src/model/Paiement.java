package model;

import java.util.Date;

public class Paiement {
    private int idPaiement;
    private int idEtudiant;
    private Date datePaiement;
    private double montant;
    private String typeFrais;
    
    
    // Constructeurs
    public Paiement() {
        
    }
    
    public Paiement(int idPaiement, Date datePaiement, double montant, String typeFrais, int idEtudiant) {
        this.idPaiement = idPaiement;
        this.datePaiement = datePaiement;
        this.montant = montant;
        this.typeFrais = typeFrais;
        this.idEtudiant = idEtudiant;
    }
    
    // Getters and Setters
    public int getIdPaiement() {
        return idPaiement;
    }
    
    public void setIdPaiement(int idPaiement) {
        this.idPaiement = idPaiement;
    }
    
    public Date getDatePaiement() {
        return datePaiement;
    }
    
    public void setDatePaiement(Date datePaiement) {
        this.datePaiement = datePaiement;
    }
    
    public double getMontant() {
        return montant;
    }
    
    public void setMontant(double montant) {
        this.montant = montant;
    }
    
    public String getTypeFrais() {
        return typeFrais;
    }
    
    public void setTypeFrais(String typeFrais) {
        this.typeFrais = typeFrais;
    }
    
    public int getIdEtudiant() {
        return idEtudiant;
    }
    
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }
    
    @Override
    public String toString() {
        return "Paiement { " +
                "idPaiement=" + idPaiement +
                ", datePaiement='" + datePaiement + '\'' +
                ", montant='" + montant + '\'' +
                ", typeFrais=" + typeFrais + '\'' +
                ", idEtudiant=" + idEtudiant +
                "}";
    }
}
