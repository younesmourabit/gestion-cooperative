<%-- jsp/client/apropos.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>À Propos - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .container { max-width: 900px; margin: 30px auto; padding: 0 20px; }
        h1 { text-align: center; color: #2c3e50; margin-bottom: 40px; }
        .content-box { background: white; padding: 40px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); }
        h2 { color: #27ae60; margin-top: 30px; margin-bottom: 15px; }
        p { color: #7f8c8d; line-height: 1.8; margin-bottom: 20px; font-size: 16px; }
        ul { color: #7f8c8d; line-height: 2; font-size: 16px; padding-left: 20px; }
        ul li { margin-bottom: 10px; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <h1>🌾 À Propos de Nous</h1>
        
        <div class="content-box">
            <h2>Notre Histoire</h2>
            <p>
                Fondée en 2024, la Coopérative Bio est née de la passion de producteurs locaux 
                déterminés à offrir des produits agricoles de qualité supérieure, cultivés dans 
                le respect de l'environnement et des traditions agricoles marocaines.
            </p>
            
            <h2>Notre Mission</h2>
            <p>
                Nous nous engageons à fournir des produits 100% biologiques, frais et locaux, 
                en soutenant l'agriculture durable et en créant un lien direct entre les 
                producteurs et les consommateurs.
            </p>
            
            <h2>Nos Valeurs</h2>
            <ul>
                <li><strong>Qualité:</strong> Des produits certifiés bio de la plus haute qualité</li>
                <li><strong>Transparence:</strong> Traçabilité complète de la ferme à votre table</li>
                <li><strong>Durabilité:</strong> Respect de l'environnement et pratiques écologiques</li>
                <li><strong>Équité:</strong> Rémunération juste pour nos producteurs</li>
                <li><strong>Communauté:</strong> Soutien de l'économie locale</li>
            </ul>
            
            <h2>Notre Engagement</h2>
            <p>
                Chaque produit que nous proposons est soigneusement sélectionné et contrôlé 
                pour garantir sa qualité et son authenticité. Nous travaillons directement 
                avec des agriculteurs locaux qui partagent notre vision d'une agriculture 
                respectueuse et durable.
            </p>
        </div>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>