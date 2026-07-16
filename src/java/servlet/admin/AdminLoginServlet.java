// ===== servlet/admin/AdminLoginServlet.java =====
package servlet.admin;

import model.Utilisateur;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Vérification accès admin - Filtre sur toutes les pages admin
 */
@WebServlet("/admin/*")
public class AdminLoginServlet extends HttpServlet {
    
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Vérifier session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // Vérifier rôle ADMIN
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        if (!user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/accueil");
            return;
        }
        
        // Autoriser accès
        super.service(request, response);
    }
}