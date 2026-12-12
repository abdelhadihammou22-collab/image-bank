package fr.urn.mastersime.model;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@ApplicationScoped
public class GalleryService {

    @Inject
    private ImageBank imageBank;

    // Initialise la banque d'images
    public void initialize(Path imagesDirectory) throws IOException {
        imageBank.loadImages(imagesDirectory);
    }

    public List<ImageCategory> getCategories() {
        return imageBank.getCategories();
    }

    public List<Image> getRandomImages(int count) {
        return imageBank.getRandomImages(count);
    }

    public List<Image> getRandomImages(
            String category, int count) {
        return imageBank.getRandomImages(category, count);
    }
}
