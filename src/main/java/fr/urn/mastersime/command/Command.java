package fr.urn.mastersime.command;
import jakarta.servlet.http.HttpServletRequest;
//Chaque commande traite la requête et renvoie la vue (JSP) à afficher
public abstract class Command {
    public static final String VIEW_GALLERY = "/gallery.jsp";
    public static final String VIEW_CUSTOM  = "/custom.jsp";
    public static final String VIEW_ERROR   = "/error.jsp";

    

    public abstract String process(HttpServletRequest request);
}