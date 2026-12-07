package fr.urn.mastersime.model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ImageCategory implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private List<Image> images = new ArrayList<>();

    public ImageCategory() { }
    public ImageCategory(String name) {
        this.name = name;
    }

    public void addImage(Image image) {
        images.add(image);
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Image> getImages() { return images; }
    public void setImages(List<Image> images) { this.images = images; }
}