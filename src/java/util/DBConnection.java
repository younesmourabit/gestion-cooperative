package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaire pour gérer la connexion à la base de données MySQL
 */
public class DBConnection {
    
    // Configuration de la base de données
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_cooperative";
    private static final String USER = "root";
    private static final String PASSWORD = "2002"; // Modifier selon votre configuration
    
    // Chargement du driver MySQL
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("[DBConnection] Driver MySQL chargé avec succès");
        } catch (ClassNotFoundException e) {
            System.err.println("[DBConnection] Erreur : Driver MySQL introuvable");
            e.printStackTrace();
            throw new RuntimeException("Driver MySQL non trouvé", e);
        }
    }
    
    /**
     * Obtenir une connexion à la base de données
     * @return Connection
     * @throws SQLException
     */
    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("[DBConnection] Connexion établie");
            return conn;
        } catch (SQLException e) {
            System.err.println("[DBConnection] Erreur de connexion : " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Fermer une connexion
     * @param conn
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("[DBConnection] Connexion fermée");
            } catch (SQLException e) {
                System.err.println("[DBConnection] Erreur lors de la fermeture : " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Tester la connexion à la base de données
     * @return boolean
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            boolean isValid = conn != null && !conn.isClosed();
            System.out.println("[DBConnection] Test de connexion : " + (isValid ? "OK" : "ÉCHEC"));
            return isValid;
        } catch (SQLException e) {
            System.err.println("[DBConnection] Test de connexion échoué : " + e.getMessage());
            return false;
        }
    }
}