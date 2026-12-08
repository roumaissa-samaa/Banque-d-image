package fr.urn.mastersime.command;
import fr.urn.mastersime.service.GalleryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

@ApplicationScoped
// Cas d'usage 2 
public class CustomGalleryCommand extends Command {

    @Inject
    private GalleryService galleryService;

    @Override
    public String process(HttpServletRequest request) {
        String page = request.getParameter("page");
        if ("select".equals(page)) {
            request.setAttribute("categories", galleryService.getCategoryNames());
            return VIEW_CUSTOM;
        }
        String category = request.getParameter("category");
        String nbImages = request.getParameter("nbImages");

        int n = 0;
        try {
            n = Integer.parseInt(nbImages);
        } catch (NumberFormatException e) {
            n = 0; 
        }

        try {
            request.setAttribute("images", galleryService.getImagesByCategory(category, n));
            return VIEW_GALLERY;
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", "Impossible to get images by category: " + e.getMessage());
            return VIEW_ERROR;
        }
    }
}