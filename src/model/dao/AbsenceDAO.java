package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Absence;

public class AbsenceDAO {
    
    public boolean ajouter(Absence absence) {
        String sql = "INSERT INTO absences (date_absence, motif, id_etudiant"
                + ") VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, new java.sql.Date(absence.getDateAbsence().getTime()));
            stmt.setString(2, String.valueOf(absence.getMotif()));
            if (absence.getIdEtudiant() > 0) {
                stmt.setInt(3, absence.getIdEtudiant());
            }else {
                stmt.setNull(3, Types.INTEGER);
            }
            int affecteRows = stmt.executeUpdate();
            if (affecteRows == 0){
                return false;
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    absence.setIdEtudiant(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Absence absence) {
        String sql = "UPDATE absences SET date_absence=?, motif=?, "
                + "id_etudiant=? WHERE id_absence=?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(absence.getDateAbsence().getTime()));
            stmt.setString(2, String.valueOf(absence.getMotif()));
            if (absence.getIdEtudiant() > 0) {
                stmt.setInt(3, absence.getIdEtudiant());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            stmt.setInt(4, absence.getIdAbsence());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idAbsence) {
        String sql = "DELETE FROM absences WHERE id_absence = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idAbsence);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Absence trouverParId(int idAbsence) {
        String sql = "SELECT * FROM absences WHERE id_absence = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idAbsence);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireAbsences(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Absence> listerTous() {
        List<Absence> liste = new ArrayList<>();
        String sql = "SELECT * FROM absences";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Absence absence = extraireAbsences(rs);
                liste.add(absence);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Absence extraireAbsences(ResultSet rs) throws SQLException {
        Absence absence = new Absence();
        absence.setIdAbsence(rs.getInt("id_absence"));
        absence.setDateAbsence(rs.getDate("date_absence"));
        absence.setMotif(rs.getString("motif"));
        absence.setIdEtudiant(rs.getInt("id_etudiant"));
        
        return absence;
    }
    
}
