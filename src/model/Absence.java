package model;

import java.util.Date;

public class Absence {
    private int idAbsence;
    private int idEtudiant;
    private Date dateAbsence;
    private String motif;
    
    // Constructeurs
    public Absence() {
        
    }
    public Absence(int idAbsence, Date dateAbsence, String motif, int idEtudiant) {
        this.idAbsence = idAbsence;
        this.dateAbsence = dateAbsence;
        this.motif = motif;
        this.idEtudiant = idEtudiant;
    }
    
    // Getters and Setters
    public int getIdAbsence() {
        return idAbsence;
    }
    public void setIdAbsence(int idAbsence) {
        this.idAbsence = idAbsence;
    }
    
    public Date getDateAbsence() {
        return dateAbsence;
    }
    public void setDateAbsence(Date dateAbsence) {
        this.dateAbsence = dateAbsence;
    }
    
    public String getMotif() {
        return motif;
    }
    public void setMotif(String motif) {
        this.motif = motif;
    }
    
    public int getIdEtudiant() {
        return idEtudiant;
    }
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }
    
    @Override
    public String toString() {
        return "Absence { " +
                "idAbsence=" + idAbsence +
                ", dateAbsence='" + dateAbsence + '\'' +
                ", motif=" + motif + '\'' +
                ", idEtudiant=" + idEtudiant +
                "}";
    }
    
}
