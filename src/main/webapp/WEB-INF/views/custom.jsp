<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="fr.urn.mastersime.model.ImageCategory" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Galerie personnalisée</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/style.css">
</head>

<body>

    <div class="container">

        <h1>Galerie personnalisée</h1>

        <p>Choisissez une catégorie et le nombre d'images à afficher.</p>

        <!-- Formulaire pour choisir les images -->
        <form action="<%= request.getContextPath() %>/gallery/custom"
              method="post">

            <label for="category">Catégorie :</label>

            <select name="category" id="category" required>

                <%
                    // Récupération des catégories envoyées par le contrôleur
                    List<ImageCategory> categories =
                        (List<ImageCategory>) request.getAttribute("categories");

                    // Affichage de chaque catégorie dans la liste
                    if (categories != null) {
                        for (ImageCategory category : categories) {
                %>

                    <option value="<%= category.getName() %>">
                        <%= category.getName() %>
                        (<%= category.getImages().size() %> images)
                    </option>

                <%
                        }
                    }
                %>

            </select>

            <label for="count">Nombre d'images :</label>

            <input
                type="number"
                id="count"
                name="count"
                min="1"
                value="5"
                required
            >

            <button type="submit">Afficher la galerie</button>

        </form>

        <div class="actions">
            <a href="<%= request.getContextPath() %>/">
                Retour à l'accueil
            </a>
        </div>

    </div>

</body>
</html>