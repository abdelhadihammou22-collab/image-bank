package fr.urn.mastersime.command;

import fr.urn.mastersime.model.GalleryService;

import jakarta.servlet.http.HttpServletRequest;

public class CustomGalleryCommand extends Command {

    public CustomGalleryCommand(GalleryService galleryService) {
        super(galleryService);
    }

    @Override
    public String process(HttpServletRequest request) {

        if ("GET".equalsIgnoreCase(request.getMethod())) {

            request.setAttribute(
                    "categories",
                    galleryService.getCategories()
            );

            return "/WEB-INF/views/custom.jsp";
        }

        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            throw new IllegalArgumentException(
                    "Méthode de requête non autorisée."
            );
        }

        String category = request.getParameter("category");
        String countValue = request.getParameter("count");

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

        int count;

        try {
            count = Integer.parseInt(countValue);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Le nombre d'images doit être un entier."
            );
        }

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
