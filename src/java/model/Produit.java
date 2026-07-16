package model;

import java.sql.Timestamp;

/**
 * Classe représentant un produit de la coopérative
 */
public class Produit {
    private int id;
    private String nom;
    private double prix;
    private int quantite;
    private String description;
    private String categorie;
    private String image;
    private Timestamp dateAjout;
    
    // Constructeurs
    public Produit() {}
    
    public Produit(String nom, double prix, int quantite, String description, String categorie) {
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.description = description;
        this.categorie = categorie;
    }
    
    public Produit(int id, String nom, double prix, int quantite, String description, 
                   String categorie, String image, Timestamp dateAjout) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.description = description;
        this.categorie = categorie;
        this.image = image;
        this.dateAjout = dateAjout;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public double getPrix() {
        return prix;
    }
    
    public void setPrix(double prix) {
        this.prix = prix;
    }
    
    public int getQuantite() {
        return quantite;
    }
    
    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCategorie() {
        return categorie;
    }
    
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
    
    public String getImage() {
        return image;
    }
    
    public void setImage(String image) {
        this.image = image;
    }
    
    public Timestamp getDateAjout() {
        return dateAjout;
    }
    
    public void setDateAjout(Timestamp dateAjout) {
        this.dateAjout = dateAjout;
    }
    
    // Méthodes utilitaires
    public boolean estDisponible() {
        return this.quantite > 0;
    }
    
    public String getPrixFormate() {
        return String.format("%.2f DH", this.prix);
    }
    
    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                ", quantite=" + quantite +
                ", categorie='" + categorie + '\'' +
                '}';
    }
}