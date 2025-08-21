package model;

public class Classe {
    
    private int idClasse;
    private String nomClasse;
    private String niveau;
    
    // Constructeurs
    public Classe() {
        
    }
    
    public Classe(int idClasse, String nomClasse, String niveau) {
        this.idClasse = idClasse;
        this.nomClasse = nomClasse;
        this.niveau = niveau;
    }
    
    // Getters and Setters
    public int getIdClasse() {
        return idClasse;
    }
    
    public void setIdClasse(int idClasse) {
        this.idClasse = idClasse;
    }
    
    public String getNomClasse() {
        return nomClasse;
    }
    
    public void setNomClasse(String nomClasse) {
        this.nomClasse = nomClasse;
    }
    
    public String getNiveau() {
        return niveau;
    }
    
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    
    @Override
    public String toString() {
        return "Classe { " +
                "idClasse=" + idClasse +
                ", nomClasse='" + nomClasse + '\'' +
                ", niveau='" + niveau + 
                "}";
    }
    
}
