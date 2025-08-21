package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Enseignant;

public class EnseignantDAO {
    
    public boolean ajouter(Enseignant enseignant) {
        String sql = "INSERT INTO enseignants (nom, prenom, specialite, telephone, email) VALUES "
                + "(?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, enseignant.getNom());
            stmt.setString(2, enseignant.getPrenom());
            stmt.setString(3, enseignant.getSpecialite());
            stmt.setString(4, enseignant.getTelephone());
            stmt.setString(5, enseignant.getEmail());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Enseignant enseignant) {
        String sql = "UPDATE enseignants SET nom=?, prenom=?, specialite=?, telephone=?, email=?"
                + " WHERE id_enseignant=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, enseignant.getNom());
            stmt.setString(2, enseignant.getPrenom());
            stmt.setString(3, enseignant.getSpecialite());
            stmt.setString(4, enseignant.getTelephone());
            stmt.setString(5, enseignant.getEmail());
            stmt.setInt(6, enseignant.getIdEnseignant());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idEnseignant) {
        String sql = "DELETE FROM enseignants WHERE id_enseignant = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEnseignant);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Enseignant trouverParId(int idEnseignant) {
        String sql = "SELECT * FROM enseignants WHERE id_enseignant = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEnseignant);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireEnseignants(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Enseignant> listerTous() {
        List<Enseignant> liste = new ArrayList<>();
        String sql = "SELECT * FROM enseignants ORDER BY nom, prenom";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Enseignant enseignant = extraireEnseignants(rs);
                liste.add(enseignant);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Enseignant extraireEnseignants(ResultSet rs) throws SQLException {
        Enseignant enseignant = new Enseignant();
        enseignant.setIdEnseignant(rs.getInt("id_enseignant"));
        enseignant.setNom(rs.getString("nom"));
        enseignant.setPrenom(rs.getString("prenom"));
        enseignant.setSpecialite(rs.getString("specialite"));
        enseignant.setTelephone(rs.getString("telephone"));
        enseignant.setEmail(rs.getString("email"));
        
        return enseignant;
    }
}
