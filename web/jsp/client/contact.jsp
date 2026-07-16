<%-- jsp/client/contact.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Contact - Coopérative Bio</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .container { max-width: 1000px; margin: 30px auto; padding: 0 20px; }
        h1 { text-align: center; color: #2c3e50; margin-bottom: 40px; }
        .contact-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 30px; }
        .contact-box { background: white; padding: 30px; border-radius: 15px; box-shadow: 0 3px 15px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: 600; color: #2c3e50; }
        input, textarea { width: 100%; padding: 12px; border: 2px solid #ddd; border-radius: 8px; font-size: 15px; font-family: inherit; }
        input:focus, textarea:focus { outline: none; border-color: #27ae60; }
        .btn { width: 100%; padding: 14px; background: #27ae60; color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: 600; cursor: pointer; }
        .info-item { margin-bottom: 20px; }
        .info-item h3 { color: #2c3e50; margin-bottom: 5px; }
        .info-item p { color: #7f8c8d; line-height: 1.6; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />
    
    <div class="container">
        <h1>📧 Contactez-nous</h1>
        
        <div class="contact-grid">
            <div class="contact-box">
                <h2 style="color: #2c3e50; margin-bottom: 20px;">Envoyez-nous un message</h2>
                
                <form>
                    <div class="form-group">
                        <label for="nom">Nom complet *</label>
                        <input type="text" id="nom" name="nom" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="email">Email *</label>
                        <input type="email" id="email" name="email" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="sujet">Sujet *</label>
                        <input type="text" id="sujet" name="sujet" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="message">Message *</label>
                        <textarea id="message" name="message" rows="6" required></textarea>
                    </div>
                    
                    <button type="submit" class="btn">Envoyer le message</button>
                </form>
            </div>
            
            <div>
                <div class="contact-box" style="margin-bottom: 20px;">
                    <h2 style="color: #2c3e50; margin-bottom: 20px;">Nos Coordonnées</h2>
                    
                    <div class="info-item">
                        <div style="font-size: 24px; margin-bottom: 10px;">📍</div>
                        <h3>Adresse</h3>
                        <p>Avenue Mohammed V<br>Marrakech, Maroc</p>
                    </div>
                    
                    <div class="info-item">
                        <div style="font-size: 24px; margin-bottom: 10px;">📞</div>
                        <h3>Téléphone</h3>
                        <p>+212 5 24 XX XX XX</p>
                    </div>
                    
                    <div class="info-item">
                        <div style="font-size: 24px; margin-bottom: 10px;">✉️</div>
                        <h3>Email</h3>
                        <p>contact@cooperative-bio.ma</p>
                    </div>
                    
                    <div class="info-item">
                        <div style="font-size: 24px; margin-bottom: 10px;">🕒</div>
                        <h3>Horaires</h3>
                        <p>Lun-Ven: 8h00 - 18h00<br>Samedi: 9h00 - 13h00<br>Dimanche: Fermé</p>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <jsp:include page="/footer.jsp" />
</body>
</html>