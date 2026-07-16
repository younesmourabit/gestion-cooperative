<%-- footer.jsp --%>
<style>
    .footer {
        background: #2c3e50;
        color: white;
        margin-top: 50px;
        padding: 40px 20px 20px;
    }
    
    .footer-container {
        max-width: 1200px;
        margin: 0 auto;
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 40px;
    }
    
    .footer-section h3 {
        color: #27ae60;
        margin-bottom: 15px;
        font-size: 18px;
    }
    
    .footer-section p,
    .footer-section a {
        color: #bdc3c7;
        line-height: 1.8;
        text-decoration: none;
        display: block;
        margin-bottom: 8px;
    }
    
    .footer-section a:hover {
        color: #27ae60;
    }
    
    .footer-bottom {
        text-align: center;
        margin-top: 30px;
        padding-top: 20px;
        border-top: 1px solid #34495e;
        color: #95a5a6;
    }
</style>

<footer class="footer">
    <div class="footer-container">
        <div class="footer-section">
            <h3>? Coopérative Bio</h3>
            <p>Votre coopérative agricole de confiance pour des produits 100% bio et locaux.</p>
            <p>Depuis 2024, nous cultivons la qualité et le goût authentique.</p>
        </div>
        
        <div class="footer-section">
            <h3>Liens Rapides</h3>
            <a href="<%= request.getContextPath() %>/accueil">Accueil</a>
            <a href="<%= request.getContextPath() %>/produits">Nos Produits</a>
            <a href="<%= request.getContextPath() %>/jsp/client/contact.jsp">Contact</a>
            <a href="<%= request.getContextPath() %>/jsp/client/apropos.jsp">À Propos</a>
        </div>
        
        <div class="footer-section">
            <h3>Contact</h3>
            <p>? Avenue Mohammed V, Marrakech</p>
            <p>? +212 5 24 XX XX XX</p>
            <p>?? contact@cooperative-bio.ma</p>
            <p>? Lun-Sam: 8h00 - 18h00</p>
        </div>
        
        <div class="footer-section">
            <h3>Suivez-nous</h3>
            <p>Restez connectés sur nos réseaux sociaux pour les dernières actualités</p>
        </div>
    </div>
    
    <div class="footer-bottom">
        <p>&copy; 2024 Coopérative Bio - Tous droits réservés | Projet JEE Master</p>
    </div>
</footer>