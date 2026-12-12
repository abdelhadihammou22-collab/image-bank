<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Banque d'images</title>
</head>

<body>

    <h1>Bienvenue dans la banque d'images</h1>

    <h2>Choisissez un mode de fonctionnement</h2>

    <ul>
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

</body>
</html>
