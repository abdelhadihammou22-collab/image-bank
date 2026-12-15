<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="fr.urn.mastersime.model.Image" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Banque d'images</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/style.css">
</head>

<body>

    <div class="container">

        <!-- Le titre est envoyé par le contrôleur -->
        <h1>${title}</h1>

        <%
            // Récupération de la liste des images envoyée par le contrôleur
            List<Image> images =
                (List<Image>) request.getAttribute("images");
        %>

        <div class="gallery">

            <%
                // Vérification que la liste des images n'est pas vide
                if (images != null) {

                    // Parcours de toutes les images
                    for (Image image : images) {
            %>

                <div class="image-card">

                    <img
                        src="<%= request.getContextPath() + image.getPath() %>"
                        alt="<%= image.getName() %>"
                    >

                    <p><%= image.getName() %></p>

                </div>

            <%
                    }
                }
            %>

        </div>

        <div class="actions">

            <a href="<%= request.getContextPath() %>/gallery/random">
                Nouvelle galerie aléatoire
            </a>

            <a href="<%= request.getContextPath() %>/gallery/custom">
                Galerie personnalisée
            </a>

            <a href="<%= request.getContextPath() %>/">
                Accueil
            </a>

        </div>

    </div>

</body>
</html>