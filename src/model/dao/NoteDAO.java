package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Note;

public class NoteDAO {
    
    public boolean ajouter(Note notes) {
        String sql = "INSERT INTO notes (periode, note, id_etudiant, "
                + "id_cours) VALUES "
                + "(?, ?, ?, ?)";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, notes.getPeriode());
            stmt.setDouble(2, notes.getNote());
            if (notes.getIdEtudiant() > 0) {
                stmt.setInt(3, notes.getIdEtudiant());
            }else {
                stmt.setNull(3, Types.INTEGER);
            }
            if (notes.getIdCours()> 0) {
                stmt.setInt(4, notes.getIdCours());
            }else {
                stmt.setNull(4, Types.INTEGER);
            }
            int affecteRows = stmt.executeUpdate();
            if (affecteRows == 0){
                return false;
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    notes.setIdNote(generatedKeys.getInt(1));
                }
            }
            return true;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean modifier(Note notes) {
        String sql = "UPDATE notes SET periode=?, note=?, "
                + "id_etudiant=?, id_cours=? WHERE id_note=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, notes.getPeriode());
            stmt.setDouble(2, notes.getNote());
            if (notes.getIdEtudiant() > 0) {
                stmt.setInt(3, notes.getIdEtudiant());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            if (notes.getIdCours() > 0) {
                stmt.setInt(4, notes.getIdCours());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }
            stmt.setInt(5, notes.getIdNote());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int idNote) {
        String sql = "DELETE FROM notes WHERE id_note=?";
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idNote);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Note trouverParId(int idNote) {
        String sql = "SELECT * FROM notes WHERE id_note = ?";
        
        try(Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idNote);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return extraireNote(rs);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Note> listerTous() {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT * FROM notes";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()) {
                Note notes = extraireNote(rs);
                liste.add(notes);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    private Note extraireNote(ResultSet rs) throws SQLException {
        Note notes = new Note();
        notes.setIdNote(rs.getInt("id_note"));
        notes.setPeriode(rs.getString("periode"));
        notes.setNote(rs.getDouble("note"));
        notes.setIdEtudiant(rs.getInt("id_etudiant"));
        notes.setIdCours(rs.getInt("id_cours"));
        
        return notes;
    }
    
}
