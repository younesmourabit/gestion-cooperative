package dao;

import model.Commande;
import model.Commande.LigneCommande;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des commandes
 */
public class CommandeDAO {
    
    /**
     * Créer une nouvelle commande
     */
    public int creer(Commande commande) {
        String sql = "INSERT INTO commandes (utilisateur_id, total, statut, adresse_livraison) " +
                     "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, commande.getUtilisateurId());
            pstmt.setDouble(2, commande.getTotal());
            pstmt.setString(3, commande.getStatut());
            pstmt.setString(4, commande.getAdresseLivraison());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur création commande : " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }
    
    /**
     * Ajouter les lignes de commande
     */
    public boolean ajouterLignes(int commandeId, List<LigneCommande> lignes) {
        String sql = "INSERT INTO commande_produit (commande_id, produit_id, quantite, prix_unitaire) " +
                     "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (LigneCommande ligne : lignes) {
                pstmt.setInt(1, commandeId);
                pstmt.setInt(2, ligne.getProduitId());
                pstmt.setInt(3, ligne.getQuantite());
                pstmt.setDouble(4, ligne.getPrixUnitaire());
                pstmt.addBatch();
            }
            
            int[] results = pstmt.executeBatch();
            return results.length == lignes.size();
            
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur ajout lignes : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Récupérer toutes les commandes (pour admin)
     */
    public List<Commande> obtenirTous() {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT c.*, u.nom as nom_utilisateur FROM commandes c " +
                     "JOIN utilisateurs u ON c.utilisateur_id = u.id " +
                     "ORDER BY c.date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Commande commande = extraireCommande(rs);
                commande.setNomUtilisateur(rs.getString("nom_utilisateur"));
                commande.setLignes(obtenirLignesCommande(commande.getId()));
                commandes.add(commande);
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur récupération commandes : " + e.getMessage());
            e.printStackTrace();
        }
        
        return commandes;
    }
    
    /**
     * Récupérer les commandes d'un utilisateur
     */
    public List<Commande> obtenirParUtilisateur(int utilisateurId) {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commandes WHERE utilisateur_id = ? ORDER BY date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, utilisateurId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Commande commande = extraireCommande(rs);
                commande.setLignes(obtenirLignesCommande(commande.getId()));
                commandes.add(commande);
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur récupération commandes utilisateur : " + e.getMessage());
            e.printStackTrace();
        }
        
        return commandes;
    }
    
    /**
     * Récupérer une commande par ID
     */
    public Commande obtenirParId(int id) {
        String sql = "SELECT * FROM commandes WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Commande commande = extraireCommande(rs);
                commande.setLignes(obtenirLignesCommande(id));
                return commande;
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur récupération commande : " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Mettre à jour le statut d'une commande
     */
    public boolean mettreAJourStatut(int commandeId, String nouveauStatut) {
        String sql = "UPDATE commandes SET statut = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, commandeId);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur mise à jour statut : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Récupérer les lignes d'une commande
     */
    private List<LigneCommande> obtenirLignesCommande(int commandeId) {
        List<LigneCommande> lignes = new ArrayList<>();
        String sql = "SELECT cp.*, p.nom as nom_produit FROM commande_produit cp " +
                     "JOIN produits p ON cp.produit_id = p.id WHERE cp.commande_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, commandeId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                LigneCommande ligne = new LigneCommande();
                ligne.setId(rs.getInt("commande_id"));
                ligne.setCommandeId(rs.getInt("commande_id"));
                ligne.setProduitId(rs.getInt("produit_id"));
                ligne.setNomProduit(rs.getString("nom_produit"));
                ligne.setQuantite(rs.getInt("quantite"));
                ligne.setPrixUnitaire(rs.getDouble("prix_unitaire"));
                lignes.add(ligne);
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur récupération lignes : " + e.getMessage());
            e.printStackTrace();
        }
        
        return lignes;
    }
    
    /**
     * Obtenir le nombre total de commandes
     */
    public int obtenirNombreTotal() {
        String sql = "SELECT COUNT(*) FROM commandes";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("[CommandeDAO] Erreur comptage commandes : " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0;
    }
    
    /**
     * Extraire une commande depuis ResultSet
     */
    private Commande extraireCommande(ResultSet rs) throws SQLException {
        Commande commande = new Commande();
        commande.setId(rs.getInt("id"));
        commande.setUtilisateurId(rs.getInt("utilisateur_id"));
        commande.setDate(rs.getTimestamp("date"));
        commande.setTotal(rs.getDouble("total"));
        commande.setStatut(rs.getString("statut"));
        commande.setAdresseLivraison(rs.getString("adresse_livraison"));
        return commande;
    }
}