package dao;

import model.Produit;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des produits
 */
public class ProduitDAO {
    
    /**
     * Récupérer tous les produits
     */
    public List<Produit> obtenirTous() {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits ORDER BY nom";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                produits.add(extraireProduit(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur récupération produits : " + e.getMessage());
            e.printStackTrace();
        }
        
        return produits;
    }
    
    /**
     * Récupérer un produit par ID
     */
    public Produit obtenirParId(int id) {
        String sql = "SELECT * FROM produits WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extraireProduit(rs);
            }
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur récupération produit : " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Récupérer les produits par catégorie
     */
    public List<Produit> obtenirParCategorie(String categorie) {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE categorie = ? ORDER BY nom";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, categorie);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                produits.add(extraireProduit(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur récupération par catégorie : " + e.getMessage());
            e.printStackTrace();
        }
        
        return produits;
    }
    
    /**
     * Ajouter un nouveau produit
     */
    public boolean ajouter(Produit produit) {
        String sql = "INSERT INTO produits (nom, prix, quantite, description, categorie, image) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, produit.getNom());
            pstmt.setDouble(2, produit.getPrix());
            pstmt.setInt(3, produit.getQuantite());
            pstmt.setString(4, produit.getDescription());
            pstmt.setString(5, produit.getCategorie());
            pstmt.setString(6, produit.getImage());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur ajout produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Mettre à jour un produit
     */
    public boolean mettreAJour(Produit produit) {
        String sql = "UPDATE produits SET nom = ?, prix = ?, quantite = ?, " +
                     "description = ?, categorie = ?, image = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, produit.getNom());
            pstmt.setDouble(2, produit.getPrix());
            pstmt.setInt(3, produit.getQuantite());
            pstmt.setString(4, produit.getDescription());
            pstmt.setString(5, produit.getCategorie());
            pstmt.setString(6, produit.getImage());
            pstmt.setInt(7, produit.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur mise à jour produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Supprimer un produit
     */
    public boolean supprimer(int id) {
        String sql = "DELETE FROM produits WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur suppression produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Mettre à jour le stock d'un produit
     */
    public boolean mettreAJourStock(int produitId, int nouvelleQuantite) {
        String sql = "UPDATE produits SET quantite = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, nouvelleQuantite);
            pstmt.setInt(2, produitId);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur mise à jour stock : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Rechercher des produits par nom
     */
    public List<Produit> rechercher(String motCle) {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE nom LIKE ? OR description LIKE ? ORDER BY nom";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String pattern = "%" + motCle + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                produits.add(extraireProduit(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ProduitDAO] Erreur recherche produits : " + e.getMessage());
            e.printStackTrace();
        }
        
        return produits;
    }
    
    /**
     * Extraire un produit depuis ResultSet
     */
    private Produit extraireProduit(ResultSet rs) throws SQLException {
        Produit produit = new Produit();
        produit.setId(rs.getInt("id"));
        produit.setNom(rs.getString("nom"));
        produit.setPrix(rs.getDouble("prix"));
        produit.setQuantite(rs.getInt("quantite"));
        produit.setDescription(rs.getString("description"));
        produit.setCategorie(rs.getString("categorie"));
        produit.setImage(rs.getString("image"));
        produit.setDateAjout(rs.getTimestamp("date_ajout"));
        return produit;
    }
}