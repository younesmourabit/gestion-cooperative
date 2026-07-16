# Gestion Coopérative JEE

## 📝 Description du Projet
**Gestion Coopérative JEE** est une application web développée en Java EE (Enterprise Edition). Elle permet de gérer les activités d'une coopérative, notamment la gestion des utilisateurs, des produits et des commandes. Le projet suit l'architecture MVC (Modèle-Vue-Contrôleur) et utilise des Servlets, des JSP et une base de données MySQL.

## 🛠️ Technologies Utilisées
* **Langage :** Java (JDK 8 ou supérieur)
* **Frontend :** JSP (JavaServer Pages), HTML, CSS
* **Backend :** Java EE (Servlets)
* **Base de données :** MySQL
* **IDE recommandé :** NetBeans (Le projet contient déjà le dossier `nbproject` et `build.xml` configurés pour NetBeans/Ant)
* **Serveur d'application :** Apache Tomcat (ou GlassFish)

## 🗂️ Structure du Projet
Le projet suit une structure MVC classique :
* `src/java/model/` : Les classes représentant les entités de la base de données (Commande, Produit, Utilisateur).
* `src/java/dao/` : Les classes d'accès aux données (Data Access Object) pour interagir avec la base de données.
* `src/java/servlet/` : Les contrôleurs (Servlets) qui gèrent les requêtes HTTP, lient le modèle à la vue.
* `src/java/util/` : Classes utilitaires, notamment `DBConnection.java` pour la connexion à la base de données.
* `web/` : Les fichiers frontend (JSP, HTML, CSS).

## ⚙️ Prérequis
Avant de commencer, assurez-vous d'avoir installé les outils suivants :
1. **Java Development Kit (JDK)**
2. **Apache Tomcat** (serveur web pour exécuter l'application)
3. **Serveur MySQL** (ex: XAMPP, WAMP ou MySQL Workbench)
4. **NetBeans IDE** (optionnel mais recommandé pour ce projet)

## 🚀 Installation et Déploiement

### 1. Cloner le dépôt
```bash
git clone https://github.com/VOTRE_NOM_UTILISATEUR/gestion-cooperative-jee.git
cd gestion-cooperative-jee
```

### 2. Configuration de la base de données
1. Ouvrez votre outil de gestion MySQL (ex: phpMyAdmin, MySQL Workbench).
2. Créez une base de données nommée `gestion_cooperative`.
3. Importez le fichier SQL contenant la structure des tables (si disponible, sinon créez les tables `utilisateur`, `produit`, `commande` selon les entités du dossier `model`).
4. Ouvrez le fichier `src/java/util/DBConnection.java`.
5. Modifiez les informations de connexion si nécessaire pour correspondre à votre configuration locale :
```java
private static final String URL = "jdbc:mysql://localhost:3306/gestion_cooperative";
private static final String USER = "root";
private static final String PASSWORD = "votre_mot_de_passe"; // À modifier selon votre configuration
```

### 3. Exécution avec NetBeans
1. Ouvrez **NetBeans**.
2. Allez dans `File` > `Open Project...` et sélectionnez le dossier du projet.
3. Faites un clic droit sur le projet dans l'explorateur et sélectionnez **Resolve Missing Server Problem** (si nécessaire) pour lier Apache Tomcat.
4. Faites un clic droit sur le projet et cliquez sur **Run** (ou appuyez sur F6).
5. L'application devrait s'ouvrir dans votre navigateur par défaut (généralement à l'adresse `http://localhost:8080/GestionCooperative_JEE/`).

## 🤝 Contribution
Les contributions, les problèmes (issues) et les demandes d'ajout de fonctionnalités (pull requests) sont les bienvenus.

## 📄 Licence
[Ajoutez ici le type de licence, ex: MIT License]
