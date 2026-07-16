<%-- jsp/admin/dashboard.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Commande" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Dashboard Admin - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .navbar { background: #2c3e50; color: white; padding: 20px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { font-size: 24px; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; padding: 8px 15px; background: #e74c3c; border-radius: 5px; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 40px; }
        .stat-card { background: white; padding: 30px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); text-align: center; }
        .stat-value { font-size: 36px; font-weight: bold; color: #27ae60; margin: 10px 0; }
        .stat-label { color: #7f8c8d; font-size: 16px; }
        h2 { color: #2c3e50; margin-bottom: 20px; }
        .order-item { background: white; padding: 20px; border-radius: 10px; margin-bottom: 15px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .status { padding: 6px 15px; border-radius: 20px; font-size: 13px; font-weight: 600; }
        .status-EN_ATTENTE { background: #fff3cd; color: #856404; }
        .menu-links { display: flex; gap: 10px; }
        .menu-links a { padding: 10px 20px; background: #3498db; color: white; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌾 Admin - Coopérative Bio</h1>
        <div>
            <div class="menu-links" style="display: inline-block; margin-right: 20px;">
                <a href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a href="<%= request.getContextPath() %>/admin/produits">Produits</a>
                <a href="<%= request.getContextPath() %>/admin/commandes">Commandes</a>
            </div>
            <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
        </div>
    </div>
    
    <div class="container">
        <h2>📊 Tableau de Bord</h2>
        
        <div class="stats-grid">
            <div class="stat-card">
                <div style="font-size: 48px; margin-bottom: 10px;">📦</div>
                <div class="stat-value"><%= request.getAttribute("nombreProduits") %></div>
                <div class="stat-label">Produits</div>
            </div>
            
            <div class="stat-card">
                <div style="font-size: 48px; margin-bottom: 10px;">🛒</div>
                <div class="stat-value"><%= request.getAttribute("nombreCommandes") %></div>
                <div class="stat-label">Commandes</div>
            </div>
            
            <div class="stat-card">
                <div style="font-size: 48px; margin-bottom: 10px;">💰</div>
                <div class="stat-value"><%= String.format("%.2f", request.getAttribute("chiffreAffaires")) %> DH</div>
                <div class="stat-label">Chiffre d'Affaires</div>
            </div>
        </div>
        
        <h2>🕒 Commandes Récentes</h2>
        <%
            @SuppressWarnings("unchecked")
            List<Commande> commandesRecentes = (List<Commande>) request.getAttribute("commandesRecentes");
            if (commandesRecentes != null && !commandesRecentes.isEmpty()) {
                for (Commande cmd : commandesRecentes) {
        %>
        <div class="order-item">
            <div>
                <strong>Commande #<%= cmd.getId() %></strong> - 
                <%= cmd.getNomUtilisateur() %> - 
                <%= String.format("%.2f", cmd.getTotal()) %> DH
            </div>
            <span class="status status-<%= cmd.getStatut() %>"><%= cmd.getStatut() %></span>
        </div>
        <% } } %>
    </div>
</body>
</html>