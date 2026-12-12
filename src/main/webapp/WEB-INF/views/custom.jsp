
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="fr.urn.mastersime.model.ImageCategory" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Galerie personnalisée</title>
</head>

<body>

    <h1>Galerie personnalisée</h1>

    <p>Choisissez une catégorie et le nombre d'images à afficher.</p>

    <form method="post"
          action="${pageContext.request.contextPath}/?page=select">

        <label for="category">Catégorie :</label>

        <select name="category" id="category" required>

            <%
                List<ImageCategory> categories =
                    (List<ImageCategory>) request.getAttribute("categories");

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

        <br><br>

        <label for="count">Nombre d'images :</label>

        <input
            type="number"
            id="count"
            name="count"
            min="1"
            value="5"
            required
        >

        <br><br>

        <button type="submit">Afficher la galerie</button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/">
        Retour à l'accueil
    </a>

</body>
</html>
