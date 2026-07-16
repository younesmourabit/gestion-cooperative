<%-- jsp/client/commandes.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Commande" %>
<%@ page import="model.Commande.LigneCommande" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Mes Commandes - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .container { max-width: 1100px; margin: 30px auto; padding: 0 20px; }
        h1 { text-align: center; color: #2c3e50; margin-bottom: 40px; }
        .order-card { background: white; padding: 25px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); margin-bottom: 25px; }
        .order-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; padding-bottom: 15px; border-bottom: 2px solid #ecf0f1; }
        .order-status { padding: 8px 20px; border-radius: 20px; font-weight: 600; font-size: 14px; }
        .status-EN_ATTENTE { background: #fff3cd; color: #856404; }
        .status-VALIDEE { background: #d1ecf1; color: #0c5460; }
        .status-ANNULEE { background: #f8d7da; color: #721c24; }
        .item { padding: 10px; background: #f8f9fa; margin-bottom: 8px; border-radius: 5px; display: flex; justify-content: space-between; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <h1>📦 Mes Commandes</h1>
        
        <%
            @SuppressWarnings("unchecked")
            List<Commande> commandes = (List<Commande>) request.getAttribute("commandes");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy à HH:mm");
            
            if (commandes != null && !commandes.isEmpty()) {
                for (Commande commande : commandes) {
        %>
        
        <div class="order-card">
            <div class="order-header">
                <div>
                    <h2 style="color: #2c3e50; margin-bottom: 5px;">Commande #<%= commande.getId() %></h2>
                    <p style="color: #7f8c8d; font-size: 14px;"><%= sdf.format(commande.getDate()) %></p>
                </div>
                <span class="order-status status-<%= commande.getStatut() %>">
                    <%= commande.getStatut().replace("_", " ") %>
                </span>
            </div>
            
            <div style="margin-bottom: 20px;">
                <p style="color: #7f8c8d; margin-bottom: 5px;">
                    <strong style="color: #2c3e50;">Adresse:</strong> <%= commande.getAdresseLivraison() %>
                </p>
                <p style="color: #7f8c8d;">
                    <strong style="color: #2c3e50;">Montant total:</strong> 
                    <span style="color: #27ae60; font-weight: bold; font-size: 18px;">
                        <%= String.format("%.2f", commande.getTotal()) %> DH
                    </span>
                </p>
            </div>
            
            <h3 style="color: #2c3e50; margin-bottom: 15px; font-size: 16px;">Articles:</h3>
            <% for (LigneCommande detail : commande.getLignes()) { %>
            <div class="item">
                <span style="color: #2c3e50; font-weight: 600;">
                    <%= detail.getNomProduit() %> × <%= detail.getQuantite() %>
                </span>
                <span style="color: #27ae60; font-weight: bold;">
                    <%= String.format("%.2f", detail.getSousTotal()) %> DH
                </span>
            </div>
            <% } %>
        </div>
        
        <% } } else { %>
        
        <div style="background: white; padding: 60px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); text-align: center;">
            <div style="font-size: 80px; margin-bottom: 20px;">📦</div>
            <h2 style="color: #2c3e50; margin-bottom: 15px;">Aucune commande</h2>
            <p style="color: #7f8c8d; margin-bottom: 30px; font-size: 18px;">
                Vous n'avez pas encore passé de commande
            </p>
            <a href="<%= request.getContextPath() %>/produits" 
               style="display: inline-block; padding: 15px 40px; background: #27ae60; color: white; text-decoration: none; border-radius: 8px; font-weight: 600; font-size: 18px;">
                Voir nos produits
            </a>
        </div>
        
        <% } %>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>