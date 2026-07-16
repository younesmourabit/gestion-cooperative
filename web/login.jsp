<%-- login.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - Coopérative Agricole</title>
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
        .login-container {
            background: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            width: 100%;
            max-width: 450px;
        }
        .logo {
            text-align: center;
            margin-bottom: 30px;
        }
        .logo h1 {
            font-size: 32px;
            color: #2c3e50;
            margin-bottom: 10px;
        }
        .logo span {
            color: #27ae60;
        }
        .alert {
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            border-left: 4px solid;
        }
        .alert-error {
            background: #fee;
            color: #c33;
            border-color: #e74c3c;
        }
        .alert-success {
            background: #efe;
            color: #3c3;
            border-color: #27ae60;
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
        .checkbox-group {
            display: flex;
            align-items: center;
            gap: 8px;
            margin-bottom: 20px;
        }
        .checkbox-group input {
            width: auto;
        }
        .btn-login {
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
        .btn-login:hover {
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
    <div class="login-container">
        <div class="logo">
            <h1>🌾 Coopérative <span>Bio</span></h1>
            <p style="color: #7f8c8d; margin-top: 10px;">Connectez-vous à votre compte</p>
        </div>
        
        <% if (request.getAttribute("erreur") != null) { %>
            <div class="alert alert-error">
                ⚠️ <%= request.getAttribute("erreur") %>
            </div>
        <% } %>
        
        <% if (request.getAttribute("succes") != null) { %>
            <div class="alert alert-success">
                ✓ <%= request.getAttribute("succes") %>
            </div>
        <% } %>
        
        <form action="login" method="post">
            <div class="form-group">
                <label for="email">📧 Email</label>
                <input type="email" id="email" name="email" 
                       value="<%= request.getAttribute("emailSauvegarde") != null ? request.getAttribute("emailSauvegarde") : (request.getAttribute("email") != null ? request.getAttribute("email") : "") %>"
                       placeholder="votre@email.com" required>
            </div>
            
            <div class="form-group">
                <label for="motdepasse">🔒 Mot de passe</label>
                <input type="password" id="motdepasse" name="motdepasse" 
                       placeholder="••••••••" required>
            </div>
            
            <div class="checkbox-group">
                <input type="checkbox" id="seRappeler" name="seRappeler">
                <label for="seRappeler" style="margin: 0;">Se souvenir de moi</label>
            </div>
            
            <button type="submit" class="btn-login">Se connecter</button>
        </form>
        
        <div class="links">
            <p>Pas encore de compte ? 
                <a href="inscription">Créer un compte</a>
            </p>
        </div>
    </div>
</body>
</html>