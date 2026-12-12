package fr.urn.mastersime.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImageCategory {

    private String name;
    private List<Image> images;

    public ImageCategory(String name) {
        this.name = name;
        this.images = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addImage(Image image) {
        images.add(image);
    }

    public List<Image> getImages() {
        return Collections.unmodifiableList(images);
    }
}
