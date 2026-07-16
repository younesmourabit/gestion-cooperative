package servlet;

import dao.UtilisateurDAO;
import model.Utilisateur;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet de connexion pour CLIENT et ADMIN
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private UtilisateurDAO utilisateurDAO;
    
    @Override
    public void init() throws ServletException {
        utilisateurDAO = new UtilisateurDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Si déjà connecté, rediriger selon le rôle
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("utilisateur") != null) {
            Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
            if (user.isAdmin()) {
                response.sendRedirect("admin/dashboard");
            } else {
                response.sendRedirect("accueil");
            }
            return;
        }
        
        // Vérifier cookie pour email
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("emailUtilisateur".equals(cookie.getName())) {
                    request.setAttribute("emailSauvegarde", cookie.getValue());
                    break;
                }
            }
        }
        
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String motdepasse = request.getParameter("motdepasse");
        String seRappeler = request.getParameter("seRappeler");
        
        // Validation
        if (email == null || email.trim().isEmpty() || 
            motdepasse == null || motdepasse.trim().isEmpty()) {
            request.setAttribute("erreur", "Veuillez remplir tous les champs");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }
        
        // Authentification
        Utilisateur utilisateur = utilisateurDAO.authentifier(email.trim(), motdepasse);
        
        if (utilisateur != null) {
            // Créer session
            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", utilisateur);
            session.setAttribute("userId", utilisateur.getId());
            session.setAttribute("userName", utilisateur.getNom());
            session.setAttribute("userRole", utilisateur.getRole());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // Cookie "Se souvenir de moi"
            if ("on".equals(seRappeler)) {
                Cookie emailCookie = new Cookie("emailUtilisateur", email);
                emailCookie.setMaxAge(7 * 24 * 60 * 60); // 7 jours
                emailCookie.setPath(request.getContextPath());
                response.addCookie(emailCookie);
            } else {
                // Supprimer cookie
                Cookie emailCookie = new Cookie("emailUtilisateur", "");
                emailCookie.setMaxAge(0);
                emailCookie.setPath(request.getContextPath());
                response.addCookie(emailCookie);
            }
            
            // Redirection selon rôle
            if (utilisateur.isAdmin()) {
                response.sendRedirect("admin/dashboard");
            } else {
                response.sendRedirect("accueil");
            }
        } else {
            request.setAttribute("erreur", "Email ou mot de passe incorrect");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}