package model;

public class Note {
    private int idNote;
    private int idEtudiant;
    private String periode;
    private double note;
    private int idCours;
    
    // Constructeurs
    public Note() {
        
    }
    
    public Note(int idNote, String periode, double note, int idEtudiant, int idCours) {
        this.idNote = idNote;
        this.periode = periode;
        this.note = note;
        this.idEtudiant = idEtudiant;
        this.idCours = idCours;
    }
    
    // Getters and Setters
    public int getIdNote() {
        return idNote;
    }
    
    public void setIdNote(int idNote) {
        this.idNote = idNote;
    }
    
    public String getPeriode() {
        return periode;
    }
    
    public void setPeriode(String periode) {
        this.periode = periode;
    }
    
    public double getNote() {
        return note;
    }
    
    public void setNote(double note) {
        this.note = note;
    }
    
    public int getIdEtudiant() {
        return idEtudiant;
    }
    
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }
    
    public int getIdCours() {
        return idCours;
    }
    
    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }
    
    @Override
    public String toString() {
        return "Note { " +
                "idNote=" + idNote +
                ", periode='" + periode + '\'' +
                ", note='" + note + '\'' +
                ", idEtudiant=" + idEtudiant + '\'' +
                ", idCours=" + idCours +
                "}";
    }
    
}
