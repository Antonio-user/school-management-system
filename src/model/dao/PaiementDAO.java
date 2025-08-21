package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Paiement;

public class PaiementDAO {
    
    public boolean ajouter(Paiement paiement) {
        String sql = "INSERT INTO paiements (date_paiement, montant, type_frais, id_etudiant"
                + ") VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, new java.sql.Date(paiement.getDatePaiement().getTime()));
            stmt.setDouble(2, paiement.getMontant());
            stmt.setString(3, String.valueOf(paiement.getTypeFrais()));
            if (paiement.getIdEtudiant() > 0) {
                stmt.setInt(4, paiement.getIdEtudiant());
            }else {
                stmt.setNull(4, Types.INTEGER);
            }
            int affecteRows = stmt.executeUpdate();
            if (affecteRows == 0){
                return false;
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    paiement.setIdEtudiant(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Paiement paiement) {
        String sql = "UPDATE paiements SET date_paiement=?, montant=?, type_frais=?, "
                + "id_etudiant=? WHERE id_paiement=?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(paiement.getDatePaiement().getTime()));
            stmt.setDouble(2, paiement.getMontant());
            stmt.setString(3, String.valueOf(paiement.getTypeFrais()));
            if (paiement.getIdEtudiant() > 0) {
                stmt.setInt(4, paiement.getIdEtudiant());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }
            stmt.setInt(5, paiement.getIdPaiement());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idPaiement) {
        String sql = "DELETE FROM paiements WHERE id_paiement = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPaiement);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Paiement trouverParId(int idPaiement) {
        String sql = "SELECT * FROM paiements WHERE id_paiement = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPaiement);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extrairePaiements(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Paiement> listerTous() {
        List<Paiement> liste = new ArrayList<>();
        String sql = "SELECT * FROM paiements";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Paiement paiement = extrairePaiements(rs);
                liste.add(paiement);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Paiement extrairePaiements(ResultSet rs) throws SQLException {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(rs.getInt("id_paiement"));
        paiement.setDatePaiement(rs.getDate("date_paiement"));
        paiement.setMontant(rs.getDouble("montant"));
        paiement.setTypeFrais(rs.getString("type_frais"));
        paiement.setIdEtudiant(rs.getInt("id_etudiant"));
        
        return paiement;
    }
    
}
