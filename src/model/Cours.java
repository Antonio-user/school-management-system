package model;

public class Cours {
    private int idCours;
    private String nomCours;
    private String codeCours;
    private int idClasse;
    private int idEnseignant;
    
    // Constructeurs
    public Cours() {
        
    }
    public Cours(int idCours, String nomCours, String codeCours, 
            int idClasse, int idEnseignant) {
        this.idCours = idCours;
        this.nomCours = nomCours;
        this.codeCours = codeCours;
        this.idClasse = idClasse;
        this.idEnseignant = idEnseignant;
    }
    
    // Getters and Setters
    public int getIdCours() {
        return idCours;
    }
    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }
    
    public String getNomCours() {
        return nomCours;
    }
    public void setNomCours(String nomCours) {
        this.nomCours = nomCours;
    }
    
    public String getCodeCours() {
        return codeCours;
    }
    public void setCodeCours(String codeCours) {
        this.codeCours = codeCours;
    }
    
    public int getIdClasse() {
        return idClasse;
    }
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    public int getIdEnseignant() {
        return idEnseignant;
    }
    public void setIdEnseignant(int idEnseignant) {
        this.idEnseignant = idEnseignant;
    }
    
    @Override
    public String toString() {
        return "Cours { " +
                "idCours=" + idCours +
                ", nomCours='" + nomCours + '\'' +
                ", codeCours=" + codeCours + '\'' +
                ", idClasse=" + idClasse +
                ", idEnseignant=" + idEnseignant +
                "}";
    }
}
