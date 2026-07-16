package servlet;

import dao.ProduitDAO;
import model.Produit;
import model.Utilisateur;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet pour gérer le panier d'achat
 */
@WebServlet("/panier")
public class PanierServlet extends HttpServlet {
    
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
        if (user.isAdmin()) {
            response.sendRedirect("admin/dashboard");
            return;
        }
        
        // Afficher le panier
        request.getRequestDispatcher("/jsp/client/panier.jsp").forward(request, response);
    }
    
    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        
        // Récupérer ou créer le panier
        Map<Integer, ItemPanier> panier = (Map<Integer, ItemPanier>) session.getAttribute("panier");
        if (panier == null) {
            panier = new HashMap<>();
            session.setAttribute("panier", panier);
        }
        
        if ("ajouter".equals(action)) {
            ajouterAuPanier(request, panier);
            response.sendRedirect("produits");
        } 
        else if ("retirer".equals(action)) {
            retirerDuPanier(request, panier);
            response.sendRedirect("panier");
        } 
        else if ("modifier".equals(action)) {
            modifierQuantite(request, panier);
            response.sendRedirect("panier");
        } 
        else if ("vider".equals(action)) {
            panier.clear();
            response.sendRedirect("panier");
        }
    }
    
    private void ajouterAuPanier(HttpServletRequest request, Map<Integer, ItemPanier> panier) {
        try {
            int produitId = Integer.parseInt(request.getParameter("produitId"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            
            if (quantite <= 0) return;
            
            Produit produit = produitDAO.obtenirParId(produitId);
            
            if (produit != null && produit.getQuantite() >= quantite) {
                if (panier.containsKey(produitId)) {
                    ItemPanier item = panier.get(produitId);
                    item.setQuantite(item.getQuantite() + quantite);
                } else {
                    panier.put(produitId, new ItemPanier(produit, quantite));
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
    
    private void retirerDuPanier(HttpServletRequest request, Map<Integer, ItemPanier> panier) {
        try {
            int produitId = Integer.parseInt(request.getParameter("produitId"));
            panier.remove(produitId);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
    
    private void modifierQuantite(HttpServletRequest request, Map<Integer, ItemPanier> panier) {
        try {
            int produitId = Integer.parseInt(request.getParameter("produitId"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            
            if (quantite <= 0) {
                panier.remove(produitId);
            } else if (panier.containsKey(produitId)) {
                Produit produit = produitDAO.obtenirParId(produitId);
                if (produit != null && quantite <= produit.getQuantite()) {
                    panier.get(produitId).setQuantite(quantite);
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
    
    // Classe interne pour les items du panier
    public static class ItemPanier {
        private Produit produit;
        private int quantite;
        
        public ItemPanier(Produit produit, int quantite) {
            this.produit = produit;
            this.quantite = quantite;
        }
        
        public Produit getProduit() { return produit; }
        public void setProduit(Produit produit) { this.produit = produit; }
        
        public int getQuantite() { return quantite; }
        public void setQuantite(int quantite) { this.quantite = quantite; }
        
        public double getSousTotal() {
            return produit.getPrix() * quantite;
        }
    }
}