package fr.urn.mastersime.service;
import java.io.Serializable;
import java.util.List;
import fr.urn.mastersime.model.Image;
import fr.urn.mastersime.model.ImageBank;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
//utilise par les commandes pour récupérer les images
public class GalleryService implements Serializable {
    private static final long serialVersionUID = 1L;

    // Dépendance vers ImageBank injectée par CDI
    @Inject
    private ImageBank imageBank;

    public void loadImages(String realPath) {
        imageBank.load(realPath, "images");
    }
    public List<Image> getRandomImages(int n) {
        return imageBank.getRandomImages(n);
    }
    public List<Image> getImagesByCategory(String category, int n) {
        return imageBank.getImagesByCategory(category, n);
    }
    public List<String> getCategoryNames() {
        return imageBank.getCategoryNames();
    }
}