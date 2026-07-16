<%-- jsp/admin/produits.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Produit" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion Produits - Admin</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; margin: 0; background: #f8f9fa; }
        .navbar { background: #2c3e50; color: white; padding: 20px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { font-size: 24px; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; padding: 8px 15px; background: #e74c3c; border-radius: 5px; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .btn { padding: 10px 20px; background: #27ae60; color: white; border: none; border-radius: 5px; cursor: pointer; font-weight: 600; }
        .btn-danger { background: #e74c3c; }
        table { width: 100%; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 3px 15px rgba(0,0,0,0.1); }
        th, td { padding: 15px; text-align: left; border-bottom: 1px solid #ecf0f1; }
        th { background: #f8f9fa; font-weight: 600; }
        .menu-links { display: flex; gap: 10px; }
        .menu-links a { padding: 10px 20px; background: #3498db; color: white; text-decoration: none; border-radius: 5px; }
        .modal { display: none; position: fixed; z-index: 1000; left: 0; top: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); }
        .modal-content { background: white; margin: 50px auto; padding: 30px; border-radius: 15px; width: 500px; }
        .form-group { margin-bottom: 15px; }
        .form-group input, .form-group textarea, .form-group select { width: 100%; padding: 10px; border: 2px solid #ddd; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌾 Admin - Gestion des Produits</h1>
        <div>
            <div class="menu-links" style="display: inline-block; margin-right: 20px;">
                <a href="<%= request.getContextPath() %>/admin/dashboard">Dashboard</a>
                <a href="<%= request.getContextPath() %>/admin/produits">Produits</a>
                <a href="<%= request.getContextPath() %>/admin/commandes">Commandes</a>
            </div>
            <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
        </div>
    </div>
    
    <div class="container">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
            <h2 style="margin: 0;">📦 Liste des Produits</h2>
            <button class="btn" onclick="document.getElementById('modalAjout').style.display='block'">+ Ajouter un produit</button>
        </div>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prix (DH)</th>
                    <th>Stock</th>
                    <th>Catégorie</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    @SuppressWarnings("unchecked")
                    List<Produit> produits = (List<Produit>) request.getAttribute("produits");
                    if (produits != null) {
                        for (Produit p : produits) {
                %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getNom() %></td>
                    <td><%= String.format("%.2f", p.getPrix()) %></td>
                    <td><%= p.getQuantite() %></td>
                    <td><%= p.getCategorie() %></td>
                    <td>
                        <form action="<%= request.getContextPath() %>/admin/produits" method="post" style="display: inline;">
                            <input type="hidden" name="action" value="supprimer">
                            <input type="hidden" name="id" value="<%= p.getId() %>">
                            <button type="submit" class="btn btn-danger" onclick="return confirm('Supprimer ce produit ?')">Supprimer</button>
                        </form>
                    </td>
                </tr>
                <% } } %>
            </tbody>
        </table>
    </div>
    
    <!-- Modal Ajout -->
    <div id="modalAjout" class="modal">
        <div class="modal-content">
            <h2>Ajouter un Produit</h2>
            <form action="<%= request.getContextPath() %>/admin/produits" method="post">
                <input type="hidden" name="action" value="ajouter">
                <div class="form-group">
                    <label>Nom *</label>
                    <input type="text" name="nom" required>
                </div>
                <div class="form-group">
                    <label>Description</label>
                    <textarea name="description" rows="3"></textarea>
                </div>
                <div class="form-group">
                    <label>Prix (DH) *</label>
                    <input type="number" step="0.01" name="prix" required>
                </div>
                <div class="form-group">
                    <label>Quantité *</label>
                    <input type="number" name="quantite" required>
                </div>
                <div class="form-group">
                    <label>Catégorie *</label>
                    <select name="categorie" required>
                        <option value="Produits Laitiers">Produits Laitiers</option>
                        <option value="Fruits">Fruits</option>
                        <option value="Légumes">Légumes</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Image</label>
                    <input type="text" name="image" placeholder="nom_image.jpg">
                </div>
                <button type="submit" class="btn">Ajouter</button>
                <button type="button" class="btn btn-danger" onclick="document.getElementById('modalAjout').style.display='none'">Annuler</button>
            </form>
        </div>
    </div>
</body>
</html>