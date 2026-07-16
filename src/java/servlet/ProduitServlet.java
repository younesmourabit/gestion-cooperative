package servlet;

import dao.ProduitDAO;
import model.Produit;
import model.Utilisateur;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet pour afficher les produits et page d'accueil
 */
@WebServlet(urlPatterns = {"/accueil", "/produits"})
public class ProduitServlet extends HttpServlet {
    
    private ProduitDAO produitDAO;
    
    @Override
    public void init() throws ServletException {
        produitDAO = new ProduitDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Vérifier authentification
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login");
            return;
        }
        
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        
        // Rediriger admin vers son dashboard
        if (user.isAdmin()) {
            response.sendRedirect("admin/dashboard");
            return;
        }
        
        // Récupérer tous les produits
        List<Produit> produits = produitDAO.obtenirTous();
        request.setAttribute("produits", produits);
        
        // Déterminer quelle page afficher
        String servletPath = request.getServletPath();
        if ("/accueil".equals(servletPath)) {
            // Page d'accueil - montrer quelques produits vedette
            List<Produit> produitsVedette = produits.size() > 6 ? 
                produits.subList(0, 6) : produits;
            request.setAttribute("produitsVedette", produitsVedette);
            request.getRequestDispatcher("/jsp/client/accueil.jsp").forward(request, response);
        } else {
            // Page produits - montrer tous les produits
            request.getRequestDispatcher("/jsp/client/produits.jsp").forward(request, response);
        }
    }
}