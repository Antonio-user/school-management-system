package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Etudiant;

public class EtudiantDAO {
    
    public boolean ajouter(Etudiant etudiant) {
        String sql = "INSERT INTO etudiants (nom, prenom, date_naissance, sexe, adresse, telephone, "
                + "email, photo, id_classe) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, etudiant.getNom());
            stmt.setString(2, etudiant.getPrenom());
            stmt.setDate(3, new java.sql.Date(etudiant.getDateNaissance().getTime()));
            stmt.setString(4, String.valueOf(etudiant.getSexe()));
            stmt.setString(5, etudiant.getAdresse());
            stmt.setString(6, etudiant.getTelephone());
            stmt.setString(7, etudiant.getEmail());
            stmt.setBytes(8, etudiant.getPhoto());
            if (etudiant.getIdClasse() > 0) {
                stmt.setInt(9, etudiant.getIdClasse());
            }else {
                stmt.setNull(9, Types.INTEGER);
            }
            int affecteRows = stmt.executeUpdate();
            if (affecteRows == 0){
                return false;
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    etudiant.setIdEtudiant(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Etudiant etudiant) {
        String sql = "UPDATE etudiants SET nom=?, prenom=?, date_naissance=?, sexe=?, adresse=?, "
                + "telephone=?, email=?, photo=?, id_classe=? WHERE id_etudiant=?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, etudiant.getNom());
            stmt.setString(2, etudiant.getPrenom());
            stmt.setDate(3, new java.sql.Date(etudiant.getDateNaissance().getTime()));
            stmt.setString(4, String.valueOf(etudiant.getSexe()));
            stmt.setString(5, etudiant.getAdresse());
            stmt.setString(6, etudiant.getTelephone());
            stmt.setString(7, etudiant.getEmail());
            stmt.setBytes(8, etudiant.getPhoto());
            if (etudiant.getIdClasse() > 0) {
                stmt.setInt(9, etudiant.getIdClasse());
            } else {
                stmt.setNull(9, Types.INTEGER);
            }
            stmt.setInt(10, etudiant.getIdEtudiant());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idEtudiant) {
        String sql = "DELETE FROM etudiants WHERE id_etudiant = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEtudiant);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Etudiant trouverParId(int idEtudiant) {
        String sql = "SELECT * FROM etudiants WHERE id_etudiant = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEtudiant);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireEtudiant(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Etudiant> listerTous() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM etudiants ORDER BY nom, prenom";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Etudiant etudiant = extraireEtudiant(rs);
                liste.add(etudiant);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Etudiant extraireEtudiant(ResultSet rs) throws SQLException {
        Etudiant etudiant = new Etudiant();
        etudiant.setIdEtudiant(rs.getInt("id_etudiant"));
        etudiant.setNom(rs.getString("nom"));
        etudiant.setPrenom(rs.getString("prenom"));
        etudiant.setDateNaissance(rs.getDate("date_naissance"));
        String sexeStr = rs.getString("sexe");
        etudiant.setSexe(sexeStr != null && !sexeStr.isEmpty() ? sexeStr.charAt(0) : 'M');
        etudiant.setAdresse(rs.getString("adresse"));
        etudiant.setTelephone(rs.getString("telephone"));
        etudiant.setEmail(rs.getString("email"));
        etudiant.setPhoto(rs.getBytes("photo"));
        etudiant.setIdClasse(rs.getInt("id_classe"));
        
        return etudiant;
    }
}
