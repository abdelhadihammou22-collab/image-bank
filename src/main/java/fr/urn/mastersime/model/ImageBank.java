
package fr.urn.mastersime.model;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

@ApplicationScoped
public class ImageBank {

    private final List<ImageCategory> categories = new ArrayList<>();

    // Extensions des fichiers image acceptées
    private static final List<String> EXTENSIONS =
            List.of(".jpg", ".jpeg", ".png", ".gif", ".webp");

    public void loadImages(Path rootDirectory) throws IOException {

        categories.clear();

        if (!Files.isDirectory(rootDirectory)) {
            throw new IOException(
                    "Dossier images introuvable : " + rootDirectory
            );
        }

        // Parcours des dossiers pour récupérer les différentes catégories
        try (Stream<Path> directories = Files.list(rootDirectory)) {

            for (Path directory : directories.sorted().toList()) {

                if (!Files.isDirectory(directory)) {
                    continue;
                }

                String categoryName =
                        directory.getFileName().toString();

                ImageCategory category =
                        new ImageCategory(categoryName);

                // Recherche des images dans le dossier et ses sous-dossiers
                try (Stream<Path> files = Files.walk(directory)) {

                    files.filter(Files::isRegularFile)
                            .filter(this::isImage)
                            .sorted()
                            .forEach(file -> {

                                String relativePath =
                                        directory.relativize(file)
                                                .toString()
                                                .replace('\\', '/');

                                String imagePath = "/images/"
                                        + categoryName + "/"
                                        + relativePath;

                                category.addImage(
                                        new Image(
                                                file.getFileName().toString(),
                                                imagePath
                                        )
                                );
                            });
                }

                if (!category.getImages().isEmpty()) {
                    categories.add(category);
                }
            }
        }

        if (categories.isEmpty()) {
            throw new IOException(
                    "Aucune image trouvée dans le dossier images."
            );
        }
    }

    private boolean isImage(Path file) {

        String name = file.getFileName()
                .toString().toLowerCase();

        return EXTENSIONS.stream().anyMatch(name::endsWith);
    }

    public List<ImageCategory> getCategories() {
        return Collections.unmodifiableList(categories);
    }

    public List<Image> getAllImages() {

        List<Image> allImages = new ArrayList<>();

        for (ImageCategory category : categories) {
            allImages.addAll(category.getImages());
        }

        return allImages;
    }

    public List<Image> getRandomImages(int count) {

        List<Image> images = getAllImages();

        if (count <= 0) {
            throw new IllegalArgumentException(
                    "Le nombre d'images doit être positif."
            );
        }

        // Mélange des images avant de sélectionner le nombre demandé
        Collections.shuffle(images);

        return new ArrayList<>(
                images.subList(0, Math.min(count, images.size()))
        );
    }

    public List<Image> getRandomImages(
            String categoryName, int count) {

        // Recherche de la catégorie demandée
        ImageCategory category = categories.stream()
                .filter(c -> c.getName().equals(categoryName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Catégorie inconnue : " + categoryName
                ));

        List<Image> images =
                new ArrayList<>(category.getImages());

        if (count <= 0 || count > images.size()) {
            throw new IllegalArgumentException(
                    "Choisis un nombre entre 1 et "
                            + images.size() + " pour cette catégorie."
            );
        }

        Collections.shuffle(images);

        return new ArrayList<>(images.subList(0, count));
    }
}
