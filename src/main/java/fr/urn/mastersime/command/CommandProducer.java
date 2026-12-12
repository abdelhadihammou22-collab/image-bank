package fr.urn.mastersime.command;

import fr.urn.mastersime.model.GalleryService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;

@ApplicationScoped
public class CommandProducer {

    // Produit la commande de galerie aléatoire
    @Produces
    @Named("randomGalleryCommand")
    public RandomGalleryCommand createRandomCommand(
            GalleryService galleryService) {

        return new RandomGalleryCommand(galleryService);
    }

    // Produit la commande de galerie personnalisée
    @Produces
    @Named("customGalleryCommand")
    public CustomGalleryCommand createCustomCommand(
            GalleryService galleryService) {

        return new CustomGalleryCommand(galleryService);
    }
}
