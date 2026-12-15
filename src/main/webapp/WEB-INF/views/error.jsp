
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Erreur</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/style.css">
</head>

<body>

    <div class="container">

        <h1>Une erreur est survenue</h1>

        <div class="error">
            ${errorMessage}
        </div>

        <a class="back-link"
           href="<%= request.getContextPath() %>/">
            Retour à l'accueil
        </a>

    </div>

</body>
</html>
