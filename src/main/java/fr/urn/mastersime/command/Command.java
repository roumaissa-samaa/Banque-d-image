package fr.urn.mastersime.command;
import jakarta.servlet.http.HttpServletRequest;

public abstract class Command {
    public static final String VIEW_GALLERY = "/gallery.jsp";
    public static final String VIEW_CUSTOM  = "/custom.jsp";
    public static final String VIEW_ERROR   = "/error.jsp";

    

    public abstract String process(HttpServletRequest request);
}