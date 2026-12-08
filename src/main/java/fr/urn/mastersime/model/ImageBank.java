package fr.urn.mastersime.model;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
// Modèle : la banque d'images, une seule instance pour toute l'application
@ApplicationScoped
public class ImageBank implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<ImageCategory> categories = new ArrayList<>();
    public ImageBank() { }
    // Parcourt le dossier images 
    public void load(String realPath, String webFolder) {
        categories.clear();
        File root = new File(realPath);
        File[] dirs = root.listFiles();
        if (dirs == null) {
            return;
        }
        for (File dir : dirs) {
            if (dir.isDirectory()) {
                ImageCategory category = new ImageCategory(dir.getName());
                File[] files = dir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (f.isFile() && f.getName().toLowerCase().endsWith(".jpg")) {
                            String path = webFolder + "/" + dir.getName() + "/" + f.getName();
                            category.addImage(new Image(f.getName(), path));
                        }
                    }
                }
                categories.add(category);
            }
        }
    }

    public List<Image> getRandomImages(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Invalid number of images requested (number given: " + n + ")");
        }
        List<Image> all = new ArrayList<>();
        for (ImageCategory c : categories) {
            all.addAll(c.getImages());
        }
        return pickRandom(all, n);
    }

    public List<Image> getImagesByCategory(String categoryName, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Invalid number of images requested (number given: " + n + ")");
        }
        ImageCategory category = getCategory(categoryName);
        if (category == null) {
            throw new IllegalArgumentException("Unknown category (category given: " + categoryName + ")");
        }
        return pickRandom(category.getImages(), n);
    }

    public ImageCategory getCategory(String name) {
        for (ImageCategory c : categories) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
    }


    public List<String> getCategoryNames() {
        List<String> names = new ArrayList<>();
        for (ImageCategory c : categories) {
            names.add(c.getName());
        }
        return names;
    }
    // Tire n images au hasard, sans doublon
    private List<Image> pickRandom(List<Image> source, int n) {
        List<Image> copy = new ArrayList<>(source);
        List<Image> result = new ArrayList<>();
        while (result.size() < n && !copy.isEmpty()) {
            int index = (int) (Math.random() * copy.size());
            result.add(copy.remove(index));
        }
        return result;
    }

    public List<ImageCategory> getCategories() { return categories; }
}