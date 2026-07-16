package model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une commande client
 */
public class Commande {
    private int id;
    private int utilisateurId;
    private String nomUtilisateur;
    private Timestamp date;
    private double total;
    private String statut; // EN_ATTENTE, VALIDEE, ANNULEE
    private String adresseLivraison;
    private List<LigneCommande> lignes;
    
    // Constructeurs
    public Commande() {
        this.lignes = new ArrayList<>();
    }
    
    public Commande(int utilisateurId, double total, String adresseLivraison) {
        this.utilisateurId = utilisateurId;
        this.total = total;
        this.adresseLivraison = adresseLivraison;
        this.statut = "EN_ATTENTE";
        this.lignes = new ArrayList<>();
    }
    
    public Commande(int id, int utilisateurId, Timestamp date, double total, 
                   String statut, String adresseLivraison) {
        this.id = id;
        this.utilisateurId = utilisateurId;
        this.date = date;
        this.total = total;
        this.statut = statut;
        this.adresseLivraison = adresseLivraison;
        this.lignes = new ArrayList<>();
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUtilisateurId() {
        return utilisateurId;
    }
    
    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
    
    public String getNomUtilisateur() {
        return nomUtilisateur;
    }
    
    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }
    
    public Timestamp getDate() {
        return date;
    }
    
    public void setDate(Timestamp date) {
        this.date = date;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getAdresseLivraison() {
        return adresseLivraison;
    }
    
    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }
    
    public List<LigneCommande> getLignes() {
        return lignes;
    }
    
    public void setLignes(List<LigneCommande> lignes) {
        this.lignes = lignes;
    }
    
    public void ajouterLigne(LigneCommande ligne) {
        this.lignes.add(ligne);
    }
    
    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", utilisateurId=" + utilisateurId +
                ", total=" + total +
                ", statut='" + statut + '\'' +
                '}';
    }
    
    // ========== Classe interne LigneCommande ==========
    public static class LigneCommande {
        private int id;
        private int commandeId;
        private int produitId;
        private String nomProduit;
        private int quantite;
        private double prixUnitaire;
        
        public LigneCommande() {}
        
        public LigneCommande(int produitId, String nomProduit, int quantite, double prixUnitaire) {
            this.produitId = produitId;
            this.nomProduit = nomProduit;
            this.quantite = quantite;
            this.prixUnitaire = prixUnitaire;
        }
        
        public double getSousTotal() {
            return quantite * prixUnitaire;
        }
        
        // Getters et Setters
        public int getId() {
            return id;
        }
        
        public void setId(int id) {
            this.id = id;
        }
        
        public int getCommandeId() {
            return commandeId;
        }
        
        public void setCommandeId(int commandeId) {
            this.commandeId = commandeId;
        }
        
        public int getProduitId() {
            return produitId;
        }
        
        public void setProduitId(int produitId) {
            this.produitId = produitId;
        }
        
        public String getNomProduit() {
            return nomProduit;
        }
        
        public void setNomProduit(String nomProduit) {
            this.nomProduit = nomProduit;
        }
        
        public int getQuantite() {
            return quantite;
        }
        
        public void setQuantite(int quantite) {
            this.quantite = quantite;
        }
        
        public double getPrixUnitaire() {
            return prixUnitaire;
        }
        
        public void setPrixUnitaire(double prixUnitaire) {
            this.prixUnitaire = prixUnitaire;
        }
        
        @Override
        public String toString() {
            return "LigneCommande{" +
                    "produitId=" + produitId +
                    ", nomProduit='" + nomProduit + '\'' +
                    ", quantite=" + quantite +
                    ", prixUnitaire=" + prixUnitaire +
                    '}';
        }
    }
}