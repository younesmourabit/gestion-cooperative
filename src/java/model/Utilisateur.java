package model;

import java.sql.Timestamp;

/**
 * Classe représentant un utilisateur (CLIENT ou ADMIN)
 */
public class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String motdepasse;
    private String role; // CLIENT ou ADMIN
    private Timestamp dateInscription;
    
    // Constructeurs
    public Utilisateur() {}
    
    public Utilisateur(String nom, String email, String motdepasse) {
        this.nom = nom;
        this.email = email;
        this.motdepasse = motdepasse;
        this.role = "CLIENT";
    }
    
    public Utilisateur(int id, String nom, String email, String motdepasse, String role, Timestamp dateInscription) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motdepasse = motdepasse;
        this.role = role;
        this.dateInscription = dateInscription;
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getMotdepasse() {
        return motdepasse;
    }
    
    public void setMotdepasse(String motdepasse) {
        this.motdepasse = motdepasse;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public Timestamp getDateInscription() {
        return dateInscription;
    }
    
    public void setDateInscription(Timestamp dateInscription) {
        this.dateInscription = dateInscription;
    }
    
    // Méthodes utilitaires
    public boolean isAdmin() {
        return "ADMIN".equals(this.role);
    }
    
    public boolean isClient() {
        return "CLIENT".equals(this.role);
    }
    
    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}