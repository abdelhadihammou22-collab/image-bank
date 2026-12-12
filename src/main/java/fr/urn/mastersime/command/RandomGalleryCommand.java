
package fr.urn.mastersime.command;

import fr.urn.mastersime.model.GalleryService;

import jakarta.servlet.http.HttpServletRequest;

public class RandomGalleryCommand extends Command {

    private static final int IMAGE_COUNT = 50;

    public RandomGalleryCommand(GalleryService galleryService) {
        super(galleryService);
    }

    @Override
    public String process(HttpServletRequest request) {

        // Récupération de 50 images aléatoires
        request.setAttribute(
                "images",
                galleryService.getRandomImages(IMAGE_COUNT)
        );

        request.setAttribute(
                "title",
                "Galerie aléatoire"
        );

        // Indique au contrôleur quelle vue afficher
        return "/WEB-INF/views/gallery.jsp";
    }
}
