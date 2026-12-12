package fr.urn.mastersime.command;

import fr.urn.mastersime.model.GalleryService;

import jakarta.servlet.http.HttpServletRequest;

public abstract class Command {

    protected final GalleryService galleryService;

    public Command(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

    // Chaque commande définit son propre traitement
    public abstract String process(
            HttpServletRequest request
    );
}
