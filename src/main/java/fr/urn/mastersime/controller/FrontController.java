
package fr.urn.mastersime.controller;

import fr.urn.mastersime.command.Command;
import fr.urn.mastersime.command.RandomGalleryCommand;
import fr.urn.mastersime.command.CustomGalleryCommand;
import fr.urn.mastersime.model.GalleryService;

import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.file.Path;

@WebServlet(
        name = "FrontController",
        urlPatterns = {"", "/gallery/*"},
        loadOnStartup = 1
)
public class FrontController extends HttpServlet {

    @Inject
    private GalleryService galleryService;

    @Inject
    @Named("randomGalleryCommand")
    private RandomGalleryCommand randomCommand;

    @Inject
    @Named("customGalleryCommand")
    private CustomGalleryCommand customCommand;

    @Override
    public void init() throws ServletException {

        // Récupération du chemin du dossier contenant les images
        String imagesPath = getServletContext().getRealPath("/images");

        if (imagesPath == null) {
            throw new ServletException(
                    "Impossible de trouver le dossier images."
            );
        }

        try {
            // Chargement des images au démarrage de l'application
            galleryService.initialize(Path.of(imagesPath));

            getServletContext().log(
                    "Banque d'images chargée avec succès."
            );

        } catch (IOException e) {
            throw new ServletException(
                    "Erreur lors du chargement des images.", e
            );
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        dispatch(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        dispatch(request, response);
    }

    // Choix de la commande selon l'URL ou le paramètre reçu
    private void dispatch(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();
        String page = request.getParameter("page");

        Command command;

        if (path == null || path.isEmpty() || "/".equals(path)) {

            if (page == null || page.isBlank()) {
                command = randomCommand;

            } else if ("select".equals(page)) {
                command = customCommand;

            } else {
                showError(
                        request,
                        response,
                        HttpServletResponse.SC_NOT_FOUND,
                        "Page inconnue."
                );
                return;
            }

        } else if ("/random".equals(path)) {
            command = randomCommand;

        } else if ("/custom".equals(path)) {
            command = customCommand;

        } else {
            showError(
                    request,
                    response,
                    HttpServletResponse.SC_NOT_FOUND,
                    "Action inconnue."
            );
            return;
        }

        executeCommand(command, request, response);
    }

    // Exécution de la commande et transfert vers la vue correspondante
    private void executeCommand(
            Command command,
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String view = command.process(request);

            request.getRequestDispatcher(view)
                    .forward(request, response);

        } catch (IllegalArgumentException e) {

            showError(
                    request,
                    response,
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );

        } catch (Exception e) {

            getServletContext().log(
                    "Erreur lors du traitement de la commande.", e
            );

            showError(
                    request,
                    response,
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Une erreur interne est survenue."
            );
        }
    }

    // Affichage de la page d'erreur avec le code HTTP correspondant
    private void showError(
            HttpServletRequest request,
            HttpServletResponse response,
            int status,
            String message)
            throws ServletException, IOException {

        response.setStatus(status);
        request.setAttribute("errorMessage", message);

        request.getRequestDispatcher(
                "/WEB-INF/views/error.jsp"
        ).forward(request, response);
    }
}
