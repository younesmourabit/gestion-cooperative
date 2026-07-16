// ===== servlet/admin/GestionProduitServlet.java =====
package servlet.admin;

import dao.ProduitDAO;
import model.Produit;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet pour gérer les produits (CRUD)
 */
@WebServlet("/admin/produits")
public class GestionProduitServlet extends HttpServlet {
    
    private ProduitDAO produitDAO;
    
    @Override
    public void init() throws ServletException {
        produitDAO = new ProduitDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Produit> produits = produitDAO.obtenirTous();
        request.setAttribute("produits", produits);
        request.getRequestDispatcher("/jsp/admin/produits.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("ajouter".equals(action)) {
            ajouterProduit(request);
        } else if ("modifier".equals(action)) {
            modifierProduit(request);
        } else if ("supprimer".equals(action)) {
            supprimerProduit(request);
        }
        
        response.sendRedirect("produits");
    }
    
    private void ajouterProduit(HttpServletRequest request) {
        try {
            Produit produit = new Produit();
            produit.setNom(request.getParameter("nom"));
            produit.setPrix(Double.parseDouble(request.getParameter("prix")));
            produit.setQuantite(Integer.parseInt(request.getParameter("quantite")));
            produit.setDescription(request.getParameter("description"));
            produit.setCategorie(request.getParameter("categorie"));
            produit.setImage(request.getParameter("image"));
            
            produitDAO.ajouter(produit);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
    
    private void modifierProduit(HttpServletRequest request) {
        try {
            Produit produit = new Produit();
            produit.setId(Integer.parseInt(request.getParameter("id")));
            produit.setNom(request.getParameter("nom"));
            produit.setPrix(Double.parseDouble(request.getParameter("prix")));
            produit.setQuantite(Integer.parseInt(request.getParameter("quantite")));
            produit.setDescription(request.getParameter("description"));
            produit.setCategorie(request.getParameter("categorie"));
            produit.setImage(request.getParameter("image"));
            
            produitDAO.mettreAJour(produit);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
    
    private void supprimerProduit(HttpServletRequest request) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            produitDAO.supprimer(id);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
}