package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet de déconnexion
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Invalider session
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        // Supprimer cookie
        Cookie emailCookie = new Cookie("emailUtilisateur", "");
        emailCookie.setMaxAge(0);
        emailCookie.setPath(request.getContextPath());
        response.addCookie(emailCookie);
        
        // Rediriger vers login
        response.sendRedirect("login");
    }
}
