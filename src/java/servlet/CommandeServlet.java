package servlet;

import dao.CommandeDAO;
import dao.ProduitDAO;
import model.Commande;
import model.Commande.LigneCommande;
import model.Utilisateur;
import servlet.PanierServlet.ItemPanier;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Servlet pour gérer les commandes
 */
@WebServlet("/commande")
public class CommandeServlet extends HttpServlet {
    
    private CommandeDAO commandeDAO;
    private ProduitDAO produitDAO;
    
    @Override
    public void init() throws ServletException {
        commandeDAO = new CommandeDAO();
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
        
        // Afficher l'historique des commandes
        List<Commande> commandes = commandeDAO.obtenirParUtilisateur(user.getId());
        request.setAttribute("commandes", commandes);
        request.getRequestDispatcher("/jsp/client/commandes.jsp").forward(request, response);
    }
    
    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login");
            return;
        }
        
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        Map<Integer, ItemPanier> panier = (Map<Integer, ItemPanier>) session.getAttribute("panier");
        
        // Vérifier panier
        if (panier == null || panier.isEmpty()) {
            request.setAttribute("erreur", "Votre panier est vide");
            request.getRequestDispatcher("/jsp/client/panier.jsp").forward(request, response);
            return;
        }
        
        String adresseLivraison = request.getParameter("adresseLivraison");
        
        // Validation adresse
        if (adresseLivraison == null || adresseLivraison.trim().isEmpty()) {
            request.setAttribute("erreur", "Veuillez indiquer une adresse de livraison");
            request.getRequestDispatcher("/jsp/client/panier.jsp").forward(request, response);
            return;
        }
        
        // Calculer total
        double total = 0;
        for (ItemPanier item : panier.values()) {
            total += item.getSousTotal();
        }
        
        // Créer commande
        Commande commande = new Commande(user.getId(), total, adresseLivraison.trim());
        int commandeId = commandeDAO.creer(commande);
        
        if (commandeId > 0) {
            // Préparer lignes de commande
            List<LigneCommande> lignes = new ArrayList<>();
            
            for (ItemPanier item : panier.values()) {
                LigneCommande ligne = new LigneCommande(
                    item.getProduit().getId(),
                    item.getProduit().getNom(),
                    item.getQuantite(),
                    item.getProduit().getPrix()
                );
                lignes.add(ligne);
                
                // Mettre à jour stock
                int nouveauStock = item.getProduit().getQuantite() - item.getQuantite();
                produitDAO.mettreAJourStock(item.getProduit().getId(), nouveauStock);
            }
            
            // Ajouter lignes
            if (commandeDAO.ajouterLignes(commandeId, lignes)) {
                // Vider panier
                panier.clear();
                
                request.setAttribute("succes", "Commande validée avec succès ! Numéro : #" + commandeId);
                request.setAttribute("commandeId", commandeId);
                request.getRequestDispatcher("/jsp/client/confirmation.jsp").forward(request, response);
            } else {
                request.setAttribute("erreur", "Erreur lors de la création de la commande");
                request.getRequestDispatcher("/jsp/client/panier.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("erreur", "Erreur lors de la création de la commande");
            request.getRequestDispatcher("/jsp/client/panier.jsp").forward(request, response);
        }
    }
}