// ===== servlet/admin/GestionCommandeServlet.java =====
package servlet.admin;

import dao.CommandeDAO;
import model.Commande;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet pour gérer les commandes (validation, annulation)
 */
@WebServlet("/admin/commandes")
public class GestionCommandeServlet extends HttpServlet {
    
    private CommandeDAO commandeDAO;
    
    @Override
    public void init() throws ServletException {
        commandeDAO = new CommandeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Commande> commandes = commandeDAO.obtenirTous();
        request.setAttribute("commandes", commandes);
        request.getRequestDispatcher("/jsp/admin/commandes.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int commandeId = Integer.parseInt(request.getParameter("commandeId"));
            String nouveauStatut = request.getParameter("statut");
            
            commandeDAO.mettreAJourStatut(commandeId, nouveauStatut);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect("commandes");
    }
}