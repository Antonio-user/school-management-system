package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Classe;

public class ClasseDAO {
    
    public boolean ajouter(Classe classes) {
        String sql = "INSERT INTO classes (nom_classe, niveau) VALUES "
                + "(?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, classes.getNomClasse());
            stmt.setString(2, classes.getNiveau());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Classe classes) {
        String sql = "UPDATE classes SET nom_classe=?, niveau=?"
                + " WHERE id_classe=?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, classes.getNomClasse());
            stmt.setString(2, classes.getNiveau());
            stmt.setInt(3, classes.getIdClasse());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idClasse) {
        String sql = "DELETE FROM classes WHERE ic_classe = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idClasse);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Classe trouverParId(int idClasse) {
        String sql = "SELECT * FROM classes WHERE id_classe = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idClasse);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireClasse(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Classe> listerTous() {
        List<Classe> liste = new ArrayList<>();
        String sql = "SELECT * FROM classes ORDER BY nom_classe, niveau";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Classe classes = extraireClasse(rs);
                liste.add(classes);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Classe extraireClasse(ResultSet rs) throws SQLException {
        Classe classes = new Classe();
        classes.setIdClasse(rs.getInt("id_classe"));
        classes.setNomClasse(rs.getString("nom_classe"));
        classes.setNiveau(rs.getString("niveau"));
        
        return classes;
    }
    
}
