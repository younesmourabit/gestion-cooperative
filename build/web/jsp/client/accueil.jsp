<%-- jsp/client/accueil.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Produit" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accueil - Coopérative Bio</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            background: #f8f9fa;
        }
        
        .hero {
            background: linear-gradient(135deg, rgba(39,174,96,0.9), rgba(46,204,113,0.9));
            color: white;
            padding: 80px 20px;
            text-align: center;
        }
        
        .hero h1 {
            font-size: 48px;
            margin-bottom: 20px;
        }
        
        .hero p {
            font-size: 20px;
            margin-bottom: 30px;
        }
        
        .btn-hero {
            display: inline-block;
            padding: 15px 40px;
            background: white;
            color: #27ae60;
            text-decoration: none;
            border-radius: 50px;
            font-weight: 600;
            font-size: 18px;
            transition: 0.3s;
        }
        
        .btn-hero:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(0,0,0,0.3);
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 50px 20px;
        }
        
        .section-title {
            text-align: center;
            margin-bottom: 40px;
        }
        
        .section-title h2 {
            font-size: 36px;
            color: #2c3e50;
            margin-bottom: 10px;
        }
        
        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 30px;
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
        }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <section class="hero">
        <h1>🌾 Bienvenue à la Coopérative Bio</h1>
        <p>Des produits frais, locaux et 100% biologiques</p>
        <a href="<%= request.getContextPath() %>/produits" class="btn-hero">
            Découvrir nos produits
        </a>
    </section>
    
    <div class="container">
        <div class="section-title">
            <h2>Nos Produits Vedette</h2>
            <p style="color: #7f8c8d; font-size: 18px;">Découvrez notre sélection</p>
        </div>
        
        <div class="products-grid">
            <%
                @SuppressWarnings("unchecked")
                List<Produit> produitsVedette = (List<Produit>) request.getAttribute("produitsVedette");
                if (produitsVedette != null && !produitsVedette.isEmpty()) {
                    for (Produit produit : produitsVedette) {
                        String emoji = "🥛";
                        if ("Fruits".equals(produit.getCategorie())) emoji = "🍎";
                        else if ("Légumes".equals(produit.getCategorie())) emoji = "🥕";
            %>
                <div class="product-card">
                    <div class="product-image"><%= emoji %></div>
                    <div class="product-info">
                        <div class="product-name"><%= produit.getNom() %></div>
                        <p style="color: #7f8c8d; font-size: 14px; margin: 10px 0;">
                            <%= produit.getDescription() %>
                        </p>
                        <div class="product-price">
                            <%= String.format("%.2f", produit.getPrix()) %> DH
                        </div>
                    </div>
                </div>
            <%
                    }
                }
            %>
        </div>
        
        <div style="text-align: center; margin-top: 40px;">
            <a href="<%= request.getContextPath() %>/produits" class="btn-hero">
                Voir tous nos produits →
            </a>
        </div>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>