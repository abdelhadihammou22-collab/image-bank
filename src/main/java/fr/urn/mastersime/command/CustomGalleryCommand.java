package fr.urn.mastersime.command;

import fr.urn.mastersime.model.GalleryService;

import jakarta.servlet.http.HttpServletRequest;

public class CustomGalleryCommand extends Command {

    public CustomGalleryCommand(GalleryService galleryService) {
        super(galleryService);
    }

    @Override
    public String process(HttpServletRequest request) {

        // En GET, prépare les catégories à afficher dans le formulaire.
        if ("GET".equalsIgnoreCase(request.getMethod())) {

            request.setAttribute(
                    "categories",
                    galleryService.getCategories()
            );

            return "/WEB-INF/views/custom.jsp";
        }

        // Le formulaire doit être envoyé avec la méthode POST.
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            throw new IllegalArgumentException(
                    "Méthode de requête non autorisée."
            );
        }

        String category = request.getParameter("category");
        String countValue = request.getParameter("count");

        // Vérifie que les champs du formulaire ont été renseignés.
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Veuillez choisir une catégorie."
            );
        }

        if (countValue == null || countValue.isBlank()) {
            throw new IllegalArgumentException(
                    "Veuillez indiquer le nombre d'images."
            );
        }

        // Convertit le nombre reçu en texte en entier.
        int count;

        try {
            count = Integer.parseInt(countValue);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Le nombre d'images doit être un entier."
            );
        }

        // Récupère les images demandées et transmet les données à la page JSP.
        request.setAttribute(
                "images",
                galleryService.getRandomImages(category, count)
        );

        request.setAttribute(
                "title",
                "Galerie personnalisée : " + category
        );

        return "/WEB-INF/views/gallery.jsp";
    }
}
