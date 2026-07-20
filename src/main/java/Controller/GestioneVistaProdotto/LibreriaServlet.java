package Controller.GestioneVistaProdotto;

import Controller.GestioneUtente.MyServletException;
import Model.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet("/Libreria")
public class LibreriaServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Utente utente = (Utente) request.getSession().getAttribute("utente");
        if (utente != null) {

            ProdottoDAO service = new ProdottoDAO();

            String pagstr = request.getParameter("pag");
            int pag = 1;
            if (pagstr != null && !pagstr.isEmpty()) {
                try {
                    pag = Integer.parseInt(pagstr);
                } catch (NumberFormatException e) {
                    pag = 1;
                }
            }

            int perpag = 10;

            // USA IL METODO countByLibreria per ottenere il totale
            int totaleprodotti = service.countByLibreria(utente.getId());

            if (totaleprodotti > 0) {
                int npag = (totaleprodotti + perpag - 1) / perpag;

                // Correzione: assicura che pag sia nel range valido
                if (pag > npag) {
                    pag = npag;
                }
                if (pag < 1) {
                    pag = 1;
                }

                request.setAttribute("pag", pag);
                request.setAttribute("npag", npag);

                List<Prodotto> prodotti = service.doRetrieveByLibreria(utente.getId(), (pag - 1) * perpag, perpag);

                request.setAttribute("libreria", prodotti);

            } else {
                request.setAttribute("pag", 1);
                request.setAttribute("npag", 0);
                request.setAttribute("libreria", Collections.emptyList());
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/results/libreria.jsp");
            dispatcher.forward(request, response);

        } else {
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
        }

    }
}