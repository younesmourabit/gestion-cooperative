// ===== InscriptionServlet.java =====
package servlet;

import dao.UtilisateurDAO;
import model.Utilisateur;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet d'inscription pour les nouveaux clients
 */
@WebServlet("/inscription")
public class InscriptionServlet extends HttpServlet {
    
    private UtilisateurDAO utilisateurDAO;
    
    @Override
    public void init() throws ServletException {
        utilisateurDAO = new UtilisateurDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/inscription.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String motdepasse = request.getParameter("motdepasse");
        String confirmMotdepasse = request.getParameter("confirmMotdepasse");
        
        // Validation
        if (nom == null || nom.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            motdepasse == null || motdepasse.trim().isEmpty() ||
            confirmMotdepasse == null || confirmMotdepasse.trim().isEmpty()) {
            
            request.setAttribute("erreur", "Tous les champs sont obligatoires");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }
        
        // Validation email
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            request.setAttribute("erreur", "Format d'email invalide");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }
        
        // Vérifier correspondance mots de passe
        if (!motdepasse.equals(confirmMotdepasse)) {
            request.setAttribute("erreur", "Les mots de passe ne correspondent pas");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }
        
        // Longueur mot de passe
        if (motdepasse.length() < 6) {
            request.setAttribute("erreur", "Le mot de passe doit contenir au moins 6 caractères");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }
        
        // Vérifier si email existe
        if (utilisateurDAO.emailExiste(email.trim())) {
            request.setAttribute("erreur", "Cet email est déjà utilisé");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }
        
        // Créer utilisateur
        Utilisateur nouvelUtilisateur = new Utilisateur(nom.trim(), email.trim(), motdepasse);
        
        if (utilisateurDAO.inscrire(nouvelUtilisateur)) {
            request.setAttribute("succes", "Inscription réussie ! Vous pouvez maintenant vous connecter.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("erreur", "Erreur lors de l'inscription. Veuillez réessayer.");
            conserverDonnees(request, nom, email);
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
        }
    }
    
    private void conserverDonnees(HttpServletRequest request, String nom, String email) {
        request.setAttribute("nom", nom);
        request.setAttribute("email", email);
    }
}