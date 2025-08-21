package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Cours;

public class CoursDAO {
    
    public boolean ajouter(Cours cours) {
        String sql = "INSERT INTO cours (nom_cours, code_cours, id_classe, "
                + "id_enseignant) VALUES "
                + "(?, ?, ?, ?)";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cours.getNomCours());
            stmt.setString(2, cours.getCodeCours());
            if (cours.getIdClasse() > 0) {
                stmt.setInt(3, cours.getIdClasse());
            }else {
                stmt.setNull(3, Types.INTEGER);
            }
            if (cours.getIdEnseignant() > 0) {
                stmt.setInt(4, cours.getIdEnseignant());
            }else {
                stmt.setNull(4, Types.INTEGER);
            }
            int affecteRows = stmt.executeUpdate();
            if (affecteRows == 0){
                return false;
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cours.setIdCours(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Cours cours) {
        String sql = "UPDATE cours SET nom_cours=?, code_cours=?, "
                + "id_classe=?, id_enseignant=? WHERE id_cours=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cours.getNomCours());
            stmt.setString(2, cours.getCodeCours());
            if (cours.getIdClasse() > 0) {
                stmt.setInt(3, cours.getIdClasse());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            if (cours.getIdEnseignant() > 0) {
                stmt.setInt(4, cours.getIdEnseignant());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }
            stmt.setInt(5, cours.getIdCours());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idCours) {
        String sql = "DELETE FROM cours WHERE id_cours=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCours);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Cours trouverParId(int idCours) {
        String sql = "SELECT * FROM cours WHERE id_cours = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCours);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireCours(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Cours> listerTous() {
        List<Cours> liste = new ArrayList<>();
        String sql = "SELECT * FROM cours ORDER BY nom_cours, code_cours";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Cours cours = extraireCours(rs);
                liste.add(cours);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Cours extraireCours(ResultSet rs) throws SQLException {
        Cours cours = new Cours();
        cours.setIdCours(rs.getInt("id_cours"));
        cours.setNomCours(rs.getString("nom_cours"));
        cours.setCodeCours(rs.getString("code_cours"));
        cours.setIdClasse(rs.getInt("id_classe"));
        cours.setIdEnseignant(rs.getInt("id_enseignant"));
        
        return cours;
    }
    
}
