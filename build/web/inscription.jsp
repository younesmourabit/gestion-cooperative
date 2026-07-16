<%-- inscription.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription - Coopérative Agricole</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }
        .register-container {
            background: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            width: 100%;
            max-width: 500px;
        }
        .logo {
            text-align: center;
            margin-bottom: 30px;
        }
        .logo h1 {
            font-size: 32px;
            color: #2c3e50;
        }
        .logo span {
            color: #27ae60;
        }
        .alert {
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            background: #fee;
            color: #c33;
            border-left: 4px solid #e74c3c;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            color: #2c3e50;
            font-weight: 500;
        }
        input[type="text"],
        input[type="email"],
        input[type="password"] {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #ddd;
            border-radius: 8px;
            font-size: 15px;
            transition: 0.3s;
        }
        input:focus {
            outline: none;
            border-color: #27ae60;
        }
        .btn-register {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #27ae60, #2ecc71);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: 0.3s;
        }
        .btn-register:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(39,174,96,0.4);
        }
        .links {
            text-align: center;
            margin-top: 20px;
        }
        .links a {
            color: #667eea;
            text-decoration: none;
            font-weight: 500;
        }
        .links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="register-container">
        <div class="logo">
            <h1>🌾 Coopérative <span>Bio</span></h1>
            <p style="color: #7f8c8d; margin-top: 10px;">Créez votre compte</p>
        </div>
        
        <% if (request.getAttribute("erreur") != null) { %>
            <div class="alert">
                ⚠️ <%= request.getAttribute("erreur") %>
            </div>
        <% } %>
        
        <form action="inscription" method="post">
            <div class="form-group">
                <label for="nom">Nom complet *</label>
                <input type="text" id="nom" name="nom" 
                       value="<%= request.getAttribute("nom") != null ? request.getAttribute("nom") : "" %>"
                       placeholder="Ex: Ahmed Alami" required>
            </div>
            
            <div class="form-group">
                <label for="email">Email *</label>
                <input type="email" id="email" name="email" 
                       value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>"
                       placeholder="votre@email.com" required>
            </div>
            
            <div class="form-group">
                <label for="motdepasse">Mot de passe * (min. 6 caractères)</label>
                <input type="password" id="motdepasse" name="motdepasse" 
                       placeholder="••••••••" required minlength="6">
            </div>
            
            <div class="form-group">
                <label for="confirmMotdepasse">Confirmer le mot de passe *</label>
                <input type="password" id="confirmMotdepasse" name="confirmMotdepasse" 
                       placeholder="••••••••" required minlength="6">
            </div>
            
            <button type="submit" class="btn-register">Créer mon compte</button>
        </form>
        
        <div class="links">
            <p>Déjà un compte ? 
                <a href="login">Se connecter</a>
            </p>
        </div>
    </div>
</body>
</html>