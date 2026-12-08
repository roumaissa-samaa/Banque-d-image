package fr.urn.mastersime.command;
import fr.urn.mastersime.service.GalleryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

@ApplicationScoped
// Cas d'usage 1 : 50 images aléatoires
public class RandomGalleryCommand extends Command {

    @Inject
    private GalleryService galleryService;

    @Override
    public String process(HttpServletRequest request) {
        try {
            request.setAttribute("images", galleryService.getRandomImages(50));
            return VIEW_GALLERY;
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", "Impossible to get random images: " + e.getMessage());
            return VIEW_ERROR;
        }
    }
}