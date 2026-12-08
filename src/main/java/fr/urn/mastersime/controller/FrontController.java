package fr.urn.mastersime.controller;
import java.io.IOException;
import fr.urn.mastersime.command.Command;
import fr.urn.mastersime.command.CommandSelector;
import fr.urn.mastersime.command.Selected;
import fr.urn.mastersime.service.GalleryService;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/gallery")
//Srvlet unique qui reçoit toutes les requêtes et les délègue aux commandes
public class FrontController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Inject
    private GalleryService galleryService;
    @Inject
    private CommandSelector commandSelector;
    @Inject @Selected
    private Command command;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        String realPath = config.getServletContext().getRealPath("/images");
        galleryService.loadImages(realPath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
    throws ServletException, IOException {
        commandSelector.setPage(request.getParameter("page"));
        String view = command.process(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(view);
        dispatcher.forward(request, response);
    }



    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        doGet(request, response);
    }
}