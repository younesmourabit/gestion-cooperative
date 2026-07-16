<%-- jsp/client/confirmation.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Confirmation - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .container { max-width: 700px; margin: 50px auto; padding: 0 20px; }
        .confirmation-box { background: white; padding: 50px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); text-align: center; }
        .btn { display: inline-block; padding: 15px 30px; color: white; text-decoration: none; border-radius: 8px; font-weight: 600; margin: 10px; }
        .btn-primary { background: #27ae60; }
        .btn-secondary { background: #3498db; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <div class="confirmation-box">
            <div style="font-size: 80px; margin-bottom: 20px;">✅</div>
            <h1 style="color: #27ae60; margin-bottom: 20px;">Commande Confirmée !</h1>
            <p style="color: #7f8c8d; font-size: 18px; line-height: 1.8; margin-bottom: 30px;">
                Votre commande <strong>#<%= request.getAttribute("commandeId") %></strong> 
                a été enregistrée avec succès.
            </p>
            <div>
                <a href="<%= request.getContextPath() %>/commande" class="btn btn-primary">
                    Voir mes commandes
                </a>
                <a href="<%= request.getContextPath() %>/accueil" class="btn btn-secondary">
                    Retour à l'accueil
                </a>
            </div>
        </div>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>