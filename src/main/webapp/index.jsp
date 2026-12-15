<%@ page contentType="text/html;charset=UTF-8" language="java" %>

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

        <h1>Bienvenue dans la banque d'images</h1>

        <p>
            Découvrez notre banque d'images et choisissez
            le mode de consultation qui vous convient.
        </p>

        <h2>Choisissez un mode de fonctionnement</h2>

        <ul class="menu">

            <li>
                <a href="${pageContext.request.contextPath}/gallery/random">
                    Galerie aléatoire
                </a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/gallery/custom">
                    Galerie personnalisée
                </a>
            </li>

        </ul>

    </div>

</body>
</html>
