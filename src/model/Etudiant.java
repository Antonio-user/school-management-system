package model;

import java.util.Date;

public class Etudiant {
    private int idEtudiant;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private char sexe;
    private String adresse;
    private String telephone;
    private String email;
    private byte[] photo;
    
    private int idClasse;
    
    // Constructeurs
    public Etudiant(){
        
    }
    public Etudiant(int idEtudiant, String nom, String prenom, Date dateNaissance, char sexe
    , String adresse, String telephone, String email, byte[] photo, int idClasse){
        this.idEtudiant = idEtudiant;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.photo = photo;
        this.idClasse = idClasse;
    }
    
    // Getters and Setters
    public int getIdEtudiant() {
        return idEtudiant;
    }
    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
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
    
    public Date getDateNaissance() {
        return dateNaissance;
    }
    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
    
    public char getSexe() {
        return sexe;
    }
    public void setSexe(char sexe) {
        this.sexe = sexe;
    }
    
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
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
    
    public byte[] getPhoto() {
        return photo;
    }
    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }
    
    public int getIdClasse() {
        return idClasse;
    }
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    @Override
    public String toString() {
        return "Etudiant { " +
                "idEtudiant=" + idEtudiant +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", sexe=" + sexe +
                ", adresse=" + adresse +
                ", telephone=" + telephone +
                ", email=" + email +
                ", idClasse=" + idClasse +
                "}";
    }
}
