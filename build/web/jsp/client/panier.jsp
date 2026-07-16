<%-- jsp/client/panier.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="servlet.PanierServlet.ItemPanier" %>
<%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Mon Panier - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .container { max-width: 1000px; margin: 30px auto; padding: 0 20px; }
        h1 { text-align: center; color: #2c3e50; margin-bottom: 30px; }
        .cart-container { background: white; padding: 30px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 15px; text-align: left; border-bottom: 1px solid #ecf0f1; }
        th { background: #f8f9fa; font-weight: 600; color: #2c3e50; }
        .total-section { text-align: right; font-size: 24px; font-weight: bold; margin: 30px 0; padding: 20px; background: #f8f9fa; border-radius: 10px; }
        .btn { padding: 12px 30px; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: 600; transition: 0.3s; }
        .btn-remove { background: #e74c3c; }
        .btn-checkout { background: #27ae60; font-size: 18px; }
        .btn-clear { background: #95a5a6; }
        .checkout-form { border-top: 2px solid #ecf0f1; padding-top: 30px; margin-top: 20px; }
        textarea { width: 100%; padding: 12px; border: 2px solid #ddd; border-radius: 8px; font-family: inherit; resize: vertical; }
        .empty-cart { text-align: center; padding: 60px; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <h1>🛒 Mon Panier</h1>
        
        <%
            @SuppressWarnings("unchecked")
            Map<Integer, ItemPanier> panier = (Map<Integer, ItemPanier>) session.getAttribute("panier");
            if (panier != null && !panier.isEmpty()) {
                double total = 0;
        %>
        
        <div class="cart-container">
            <table>
                <thead>
                    <tr>
                        <th>Produit</th>
                        <th>Prix unitaire</th>
                        <th>Quantité</th>
                        <th>Sous-total</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (ItemPanier item : panier.values()) {
                            total += item.getSousTotal();
                    %>
                    <tr>
                        <td><strong><%= item.getProduit().getNom() %></strong></td>
                        <td style="color: #27ae60; font-weight: 600;"><%= String.format("%.2f", item.getProduit().getPrix()) %> DH</td>
                        <td>
                            <form action="<%= request.getContextPath() %>/panier" method="post" style="display: inline;">
                                <input type="hidden" name="action" value="modifier">
                                <input type="hidden" name="produitId" value="<%= item.getProduit().getId() %>">
                                <input type="number" name="quantite" value="<%= item.getQuantite() %>" 
                                       min="1" max="<%= item.getProduit().getQuantite() %>"
                                       onchange="this.form.submit()"
                                       style="width: 70px; padding: 8px; border: 2px solid #ddd; border-radius: 5px;">
                            </form>
                        </td>
                        <td style="color: #27ae60; font-weight: bold; font-size: 18px;"><%= String.format("%.2f", item.getSousTotal()) %> DH</td>
                        <td>
                            <form action="<%= request.getContextPath() %>/panier" method="post" style="display: inline;">
                                <input type="hidden" name="action" value="retirer">
                                <input type="hidden" name="produitId" value="<%= item.getProduit().getId() %>">
                                <button type="submit" class="btn btn-remove">Retirer</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
            
            <div class="total-section">
                Total: <span style="color: #27ae60;"><%= String.format("%.2f", total) %> DH</span>
            </div>
            
            <div style="text-align: right; margin-bottom: 20px;">
                <form action="<%= request.getContextPath() %>/panier" method="post" style="display: inline;">
                    <input type="hidden" name="action" value="vider">
                    <button type="submit" class="btn btn-clear">Vider le panier</button>
                </form>
            </div>
            
            <div class="checkout-form">
                <h3 style="color: #2c3e50; margin-bottom: 20px;">Finaliser la commande</h3>
                <form action="<%= request.getContextPath() %>/commande" method="post">
                    <label style="display: block; margin-bottom: 8px; font-weight: 600; color: #2c3e50;">
                        Adresse de livraison *
                    </label>
                    <textarea name="adresseLivraison" rows="4" required
                              placeholder="Entrez votre adresse complète de livraison"></textarea>
                    <button type="submit" class="btn btn-checkout" style="width: 100%; margin-top: 15px;">
                        Valider la commande
                    </button>
                </form>
            </div>
        </div>
        
        <% } else { %>
        
        <div class="cart-container empty-cart">
            <div style="font-size: 80px; margin-bottom: 20px;">🛒</div>
            <h2 style="color: #2c3e50; margin-bottom: 15px;">Votre panier est vide</h2>
            <p style="color: #7f8c8d; margin-bottom: 30px; font-size: 18px;">
                Découvrez nos produits bio et ajoutez-les à votre panier
            </p>
            <a href="<%= request.getContextPath() %>/produits" class="btn btn-checkout" style="text-decoration: none; display: inline-block;">
                Voir nos produits
            </a>
        </div>
        
        <% } %>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>