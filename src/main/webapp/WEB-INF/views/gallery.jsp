<% @page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="fr.urn.mastersime.model.Image" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Banque d'images</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
            background: #f5f5f5;
        }

        .gallery {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
            gap: 20px;
        }

        .image-card {
            background: white;
            padding: 10px;
            border-radius: 8px;
            box-shadow: 0 2px 5px #ccc;
        }

        .image-card img {
            width: 100%;
            height: 180px;
            object-fit: cover;
        }

        .image-card p {
            text-align: center;
        }
    </style>
</head>

<body>

    <h1>${title}</h1>

    <%
        List<Image> images =
            (List<Image>) request.getAttribute("images");
    %>

    <div class="gallery">

        <% if (images != null) {
            for (Image image : images) { %>

                <div class="image-card">

                    <img
                        src="<%= request.getContextPath() + image.getPath() %>"
                        alt="<%= image.getName() %>"
                    >

                    <p><%= image.getName() %></p>

                </div>

        <%  }
           } %>

    </div>

    <br>

    <a href="<%= request.getContextPath() %>/gallery/random">
        Nouvelle galerie aléatoire
    </a>

    <br><br>

    <a href="<%= request.getContextPath() %>/gallery/custom">
        Galerie personnalisée
    </a>

    <br><br>

    <a href="<%= request.getContextPath() %>/">
        Accueil
    </a>

</body>
</html>
