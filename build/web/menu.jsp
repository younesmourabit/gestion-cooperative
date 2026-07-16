<%-- menu.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Utilisateur" %>
<%@ page import="servlet.PanierServlet.ItemPanier" %>
<%@ page import="java.util.Map" %>
<%
    Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");
    @SuppressWarnings("unchecked")
    Map<Integer, ItemPanier> panier = (Map<Integer, ItemPanier>) session.getAttribute("panier");
    int nombreArticles = (panier != null) ? panier.size() : 0;
    String currentPage = request.getRequestURI();
%>

<style>
    * { margin: 0; padding: 0; box-sizing: border-box; }
    
    .navbar {
        background: linear-gradient(135deg, #2c3e50 0%, #34495e 100%);
        padding: 0;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        position: sticky;
        top: 0;
        z-index: 1000;
    }
    
    .nav-container {
        max-width: 1200px;
        margin: 0 auto;
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 0 20px;
    }
    
    .logo {
        color: white;
        font-size: 24px;
        font-weight: bold;
        padding: 20px 0;
        text-decoration: none;
    }
    
    .logo span {
        color: #27ae60;
    }
    
    .nav-links {
        display: flex;
        list-style: none;
        gap: 5px;
        align-items: center;
    }
    
    .nav-links a {
        color: white;
        text-decoration: none;
        padding: 20px 20px;
        display: block;
        transition: all 0.3s;
        position: relative;
    }
    
    .nav-links a:hover,
    .nav-links a.active {
        background: rgba(255,255,255,0.1);
    }
    
    .nav-links a.active::after {
        content: '';
        position: absolute;
        bottom: 0;
        left: 0;
        right: 0;
        height: 3px;
        background: #27ae60;
    }
    
    .user-info {
        display: flex;
        align-items: center;
        gap: 15px;
        color: white;
    }
    
    .panier-badge {
        position: relative;
    }
    
    .panier-count {
        position: absolute;
        top: -8px;
        right: -8px;
        background: #e74c3c;
        color: white;
        border-radius: 50%;
        width: 20px;
        height: 20px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 12px;
        font-weight: bold;
    }
    
    .btn-logout {
        background: #e74c3c;
        color: white;
        padding: 8px 15px;
        border-radius: 5px;
        text-decoration: none;
        font-size: 14px;
        transition: 0.3s;
    }
    
    .btn-logout:hover {
        background: #c0392b;
    }
</style>

<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/accueil" class="logo">
            🌾 Coopérative <span>Bio</span>
        </a>
        
        <% if (utilisateur != null && !utilisateur.isAdmin()) { %>
        <ul class="nav-links">
            <li><a href="<%= request.getContextPath() %>/accueil" 
                   class="<%= currentPage.contains("accueil") ? "active" : "" %>">
                Accueil
            </a></li>
            
            <li><a href="<%= request.getContextPath() %>/produits" 
                   class="<%= currentPage.contains("produits") ? "active" : "" %>">
                Produits
            </a></li>
            
            <li><a href="<%= request.getContextPath() %>/panier" 
                   class="<%= currentPage.contains("panier") ? "active" : "" %>"
                   class="panier-badge">
                🛒 Panier
                <% if (nombreArticles > 0) { %>
                    <span class="panier-count"><%= nombreArticles %></span>
                <% } %>
            </a></li>
            
            <li><a href="<%= request.getContextPath() %>/commande">
                Mes Commandes
            </a></li>
            
            <li><a href="<%= request.getContextPath() %>/jsp/client/contact.jsp" 
                   class="<%= currentPage.contains("contact") ? "active" : "" %>">
                Contact
            </a></li>
            
            <li><a href="<%= request.getContextPath() %>/jsp/client/apropos.jsp" 
                   class="<%= currentPage.contains("apropos") ? "active" : "" %>">
                À propos
            </a></li>
        </ul>
        <% } %>
        
        <div class="user-info">
            <% if (utilisateur != null) { %>
                <span>👤 <%= utilisateur.getNom() %></span>
                <a href="<%= request.getContextPath() %>/logout" class="btn-logout">
                    Déconnexion
                </a>
            <% } else { %>
                <a href="<%= request.getContextPath() %>/login" class="btn-logout" 
                   style="background: #27ae60;">
                    Connexion
                </a>
            <% } %>
        </div>
    </div>
</nav>