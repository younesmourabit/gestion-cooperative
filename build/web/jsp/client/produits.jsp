<%-- jsp/client/produits.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Produit" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nos Produits - Coopérative Bio</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            background: #f8f9fa;
        }
        
        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }
        
        h1 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 30px;
        }
        
        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 25px;
        }
        
        .product-card {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 3px 15px rgba(0,0,0,0.1);
            transition: 0.3s;
        }
        
        .product-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 25px rgba(0,0,0,0.15);
        }
        
        .product-image {
            background: linear-gradient(135deg, #667eea, #764ba2);
            height: 200px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 70px;
        }
        
        .product-info {
            padding: 20px;
        }
        
        .product-name {
            font-size: 20px;
            font-weight: 600;
            color: #2c3e50;
            margin-bottom: 10px;
        }
        
        .product-price {
            font-size: 24px;
            font-weight: bold;
            color: #27ae60;
            margin: 15px 0;
        }
        
        .add-to-cart {
            display: flex;
            gap: 10px;
        }
        
        .add-to-cart input {
            width: 70px;
            padding: 10px;
            border: 2px solid #ddd;
            border-radius: 5px;
            text-align: center;
        }
        
        .add-to-cart button {
            flex: 1;
            padding: 10px;
            background: #27ae60;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: 600;
            transition: 0.3s;
        }
        
        .add-to-cart button:hover {
            background: #229954;
        }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <h1>🛒 Nos Produits Bio</h1>
        
        <div class="products-grid">
            <%
                @SuppressWarnings("unchecked")
                List<Produit> produits = (List<Produit>) request.getAttribute("produits");
                if (produits != null && !produits.isEmpty()) {
                    for (Produit produit : produits) {
                        String emoji = "🥛";
                        if ("Fruits".equals(produit.getCategorie())) emoji = "🍎";
                        else if ("Légumes".equals(produit.getCategorie())) emoji = "🥕";
            %>
            <div class="product-card">
                <div class="product-image"><%= emoji %></div>
                <div class="product-info">
                    <div class="product-name"><%= produit.getNom() %></div>
                    <p style="color: #7f8c8d; font-size: 14px; margin-bottom: 15px;">
                        <%= produit.getDescription() %>
                    </p>
                    <div class="product-price">
                        <%= String.format("%.2f", produit.getPrix()) %> DH
                    </div>
                    <div style="font-size: 13px; color: #95a5a6; margin-bottom: 15px;">
                        Stock: <%= produit.getQuantite() %>
                    </div>
                    
                    <form action="<%= request.getContextPath() %>/panier" method="post" class="add-to-cart">
                        <input type="hidden" name="action" value="ajouter">
                        <input type="hidden" name="produitId" value="<%= produit.getId() %>">
                        <input type="number" name="quantite" value="1" min="1" max="<%= produit.getQuantite() %>">
                        <button type="submit">Ajouter au panier</button>
                    </form>
                </div>
            </div>
            <%
                    }
                }
            %>
        </div>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>