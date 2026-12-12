
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur</title>
</head>

<body>

    <h1>Une erreur est survenue</h1>

    <p style="color: red;">
        ${errorMessage}
    </p>

    <a href="<%= request.getContextPath() %>/">
        Retour à l'accueil
    </a>

</body>
</html>
