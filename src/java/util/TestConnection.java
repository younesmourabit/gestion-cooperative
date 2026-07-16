package util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
    
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  TEST DE CONNEXION MYSQL");
        System.out.println("═══════════════════════════════════════════\n");
        
        // Test 1: Chargement du driver
        System.out.println("📦 Test 1: Chargement du driver MySQL...");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("   ✅ Driver MySQL chargé avec succès!\n");
        } catch (ClassNotFoundException e) {
            System.err.println("   ❌ ERREUR: Driver MySQL introuvable!");
            System.err.println("   ⚠️  Vérifiez que mysql-connector-j.jar est dans Libraries");
            e.printStackTrace();
            return;
        }
        
        // Test 2: Connexion à la base de données
        System.out.println("🔌 Test 2: Connexion à la base de données...");
        try (Connection conn = DBConnection.getConnection()) {
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("   ✅ Connexion établie avec succès!\n");
                
                // Test 3: Vérification de la base de données
                System.out.println("🗄️  Test 3: Vérification des tables...");
                Statement stmt = conn.createStatement();
                
                // Compter les utilisateurs
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM utilisateurs");
                if (rs.next()) {
                    int nbUsers = rs.getInt("total");
                    System.out.println("   ✅ Table 'utilisateurs': " + nbUsers + " enregistrement(s)");
                }
                
                // Compter les produits
                rs = stmt.executeQuery("SELECT COUNT(*) as total FROM produits");
                if (rs.next()) {
                    int nbProduits = rs.getInt("total");
                    System.out.println("   ✅ Table 'produits': " + nbProduits + " enregistrement(s)");
                }
                
                // Compter les commandes
                rs = stmt.executeQuery("SELECT COUNT(*) as total FROM commandes");
                if (rs.next()) {
                    int nbCommandes = rs.getInt("total");
                    System.out.println("   ✅ Table 'commandes': " + nbCommandes + " enregistrement(s)\n");
                }
                
                // Test 4: Afficher un utilisateur test
                System.out.println("👤 Test 4: Vérification compte admin...");
                rs = stmt.executeQuery("SELECT nom, email, role FROM utilisateurs WHERE role = 'ADMIN' LIMIT 1");
                if (rs.next()) {
                    String nom = rs.getString("nom");
                    String email = rs.getString("email");
                    String role = rs.getString("role");
                    System.out.println("   ✅ Admin trouvé:");
                    System.out.println("      Nom: " + nom);
                    System.out.println("      Email: " + email);
                    System.out.println("      Rôle: " + role + "\n");
                }
                
                System.out.println("═══════════════════════════════════════════");
                System.out.println("  ✅ TOUS LES TESTS SONT RÉUSSIS!");
                System.out.println("  🎉 Votre projet est prêt à être compilé!");
                System.out.println("═══════════════════════════════════════════");
                
            } else {
                System.err.println("   ❌ ERREUR: Connexion null ou fermée");
            }
            
        } catch (Exception e) {
            System.err.println("   ❌ ERREUR lors de la connexion:");
            System.err.println("\n⚠️  CAUSES POSSIBLES:");
            System.err.println("   1. Mot de passe incorrect dans DBConnection.java");
            System.err.println("   2. MySQL Server n'est pas démarré");
            System.err.println("   3. Base de données 'gestion_cooperative' n'existe pas");
            System.err.println("   4. Port 3306 déjà utilisé\n");
            e.printStackTrace();
        }
    }
}