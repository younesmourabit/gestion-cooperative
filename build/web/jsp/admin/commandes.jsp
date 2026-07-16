<%-- jsp/admin/commandes.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Commande" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion Commandes - Admin</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .navbar { background: #2c3e50; color: white; padding: 20px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { font-size: 24px; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; padding: 8px 15px; background: #e74c3c; border-radius: 5px; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .order-card { background: white; padding: 25px; border-radius: 10px; margin-bottom: 20px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); }
        .order-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px; padding-bottom: 15px; border-bottom: 2px solid #ecf0f1; }
        select { padding: 8px 15px; border: 2px solid #ddd; border-radius: 5px; }
        .btn { padding: 8px 20px; background: #27ae60; color: white; border: none; border-radius: 5px; cursor: pointer; font-weight: 600; }
        .menu-links { display: flex; gap: 10px; }
        .menu-links a { padding: 10px 20px; background: #3498db; color: white; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌾 Admin - Gestion des Commandes</h1>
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
        <h2>🛒 Liste des Commandes</h2>
        
        <%
            @SuppressWarnings("unchecked")
            List<Commande> commandes = (List<Commande>) request.getAttribute("commandes");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            
            if (commandes != null) {
                for (Commande cmd : commandes) {
        %>
        <div class="order-card">
            <div class="order-header">
                <div>
                    <strong>Commande #<%= cmd.getId() %></strong> - 
                    <%= cmd.getNomUtilisateur() %> - 
                    <%= sdf.format(cmd.getDate()) %>
                </div>
                <div><strong style="color: #27ae60; font-size: 18px;"><%= String.format("%.2f", cmd.getTotal()) %> DH</strong></div>
            </div>
            <p><strong>Adresse:</strong> <%= cmd.getAdresseLivraison() %></p>
            <form action="<%= request.getContextPath() %>/admin/commandes" method="post" style="margin-top: 15px;">
                <input type="hidden" name="commandeId" value="<%= cmd.getId() %>">
                <label>Statut:</label>
                <select name="statut">
                    <option value="EN_ATTENTE" <%= "EN_ATTENTE".equals(cmd.getStatut()) ? "selected" : "" %>>EN_ATTENTE</option>
                    <option value="VALIDEE" <%= "VALIDEE".equals(cmd.getStatut()) ? "selected" : "" %>>VALIDEE</option>
                    <option value="ANNULEE" <%= "ANNULEE".equals(cmd.getStatut()) ? "selected" : "" %>>ANNULEE</option>
                </select>
                <button type="submit" class="btn">Mettre à jour</button>
            </form>
        </div>
        <% } } %>
    </div>
</body>
</html>