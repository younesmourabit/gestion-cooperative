package dao;

import model.Utilisateur;
import util.DBConnection;
import java.sql.*;

/**
 * DAO pour la gestion des utilisateurs
 */
public class UtilisateurDAO {
    
    /**
     * Authentifier un utilisateur (CLIENT ou ADMIN)
     */
    public Utilisateur authentifier(String email, String motdepasse) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND motdepasse = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            pstmt.setString(2, motdepasse);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extraireUtilisateur(rs);
            }
        } catch (SQLException e) {
            System.err.println("[UtilisateurDAO] Erreur authentification : " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Inscrire un nouvel utilisateur CLIENT
     */
    public boolean inscrire(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateurs (nom, email, motdepasse, role) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getEmail());
            pstmt.setString(3, utilisateur.getMotdepasse());
            pstmt.setString(4, "CLIENT");
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("[UtilisateurDAO] Erreur inscription : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Vérifier si un email existe déjà
     */
    public boolean emailExiste(String email) {
        String sql = "SELECT COUNT(*) FROM utilisateurs WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("[UtilisateurDAO] Erreur vérification email : " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Récupérer un utilisateur par ID
     */
    public Utilisateur obtenirParId(int id) {
        String sql = "SELECT * FROM utilisateurs WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extraireUtilisateur(rs);
            }
        } catch (SQLException e) {
            System.err.println("[UtilisateurDAO] Erreur récupération utilisateur : " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Mettre à jour un utilisateur
     */
    public boolean mettreAJour(Utilisateur utilisateur) {
        String sql = "UPDATE utilisateurs SET nom = ?, email = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getEmail());
            pstmt.setInt(3, utilisateur.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[UtilisateurDAO] Erreur mise à jour : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Extraire un utilisateur depuis ResultSet
     */
    private Utilisateur extraireUtilisateur(ResultSet rs) throws SQLException {
        Utilisateur user = new Utilisateur();
        user.setId(rs.getInt("id"));
        user.setNom(rs.getString("nom"));
        user.setEmail(rs.getString("email"));
        user.setMotdepasse(rs.getString("motdepasse"));
        user.setRole(rs.getString("role"));
        user.setDateInscription(rs.getTimestamp("date_inscription"));
        return user;
    }
}