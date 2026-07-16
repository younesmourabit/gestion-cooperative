// ===== servlet/admin/AdminDashboardServlet.java =====
package servlet.admin;

import dao.CommandeDAO;
import dao.ProduitDAO;
import model.Commande;
import model.Produit;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet pour le tableau de bord admin
 */
@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    
    private ProduitDAO produitDAO;
    private CommandeDAO commandeDAO;
    
    @Override
    public void init() throws ServletException {
        produitDAO = new ProduitDAO();
        commandeDAO = new CommandeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Statistiques
        List<Produit> produits = produitDAO.obtenirTous();
        List<Commande> commandes = commandeDAO.obtenirTous();
        
        int nombreProduits = produits.size();
        int nombreCommandes = commandes.size();
        
        // Calculer chiffre d'affaires
        double chiffreAffaires = 0;
        for (Commande cmd : commandes) {
            if (!"ANNULEE".equals(cmd.getStatut())) {
                chiffreAffaires += cmd.getTotal();
            }
        }
        
        // Commandes récentes (5 dernières)
        List<Commande> commandesRecentes = commandes.size() > 5 ? 
            commandes.subList(0, 5) : commandes;
        
        request.setAttribute("nombreProduits", nombreProduits);
        request.setAttribute("nombreCommandes", nombreCommandes);
        request.setAttribute("chiffreAffaires", chiffreAffaires);
        request.setAttribute("commandesRecentes", commandesRecentes);
        
        request.getRequestDispatcher("/jsp/admin/dashboard.jsp").forward(request, response);
    }
}
