package model;

public class Enseignant {
    
    private int idEnseignant;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private String email;
    
    // Constructeurs
    public Enseignant() {
        
    }
    public Enseignant(int idEnseignant, String nom, String prenom, String specialite, 
            String telephone, String email) {
        this.idEnseignant = idEnseignant;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.telephone = telephone;
        this.email = email;
    }
    
    // Getters and Setters
    public int getIdEnseignant() {
        return idEnseignant;
    }
    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant = idEnseignant;
    }
    
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getSpecialite() {
        return specialite;
    }
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    
    public String getTelephone() {
        return telephone;
    }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "Etudiant { " +
                "idEnseignant=" + idEnseignant +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone=" + telephone +
                ", email=" + email +
                "}";
    }
}
