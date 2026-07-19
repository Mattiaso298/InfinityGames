package Controller.GestioneProdotto;


import Controller.GestioneUtente.MyServletException;
import Model.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

@WebServlet("/Carrello")
public class CarrelloServlet extends HttpServlet {
    boolean isCartChanged = false;

    ArrayList<Prodotto> carrello = new ArrayList<Prodotto>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        doGet(request, response);
    }

    private final ProdottoDAO prodottoDAO = new ProdottoDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession();
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        Utente utente = (Utente) request.getSession().getAttribute("utente");

        if (carrello == null) {
            carrello = new Carrello();
            if (utente != null) {
                carrello.setIdUtente(utente.getId());
            }
            session.setAttribute("carrello", carrello);
        }

        String idSt = request.getParameter("prodId");

        if (idSt != null) {
            int prodId ;

            try {
                prodId = Integer.parseInt(idSt);

            } catch (NumberFormatException e) {
                throw new MyServletException("Id prodotto non valido");
            }

            String addNumStr = request.getParameter("addNum");
            if (addNumStr != null) {
                int addNum ;
                try {
                    addNum = Integer.parseInt(addNumStr);

                } catch (NumberFormatException e) {
                    throw new MyServletException("Id prodotto non valido");
                }
                Carrello.ProdottoQuantita prodQuant = carrello.get(prodId);

                if (prodQuant != null ) {

                    prodQuant.setQuantita(prodQuant.getQuantita() + addNum);
                    if (utente != null) {
                        isCartChanged = true;
                        CarrelloDAO.setQuantita(carrello, addNum, prodId);
                    }

                } else {
                    Prodotto prodotto = prodottoDAO.doRetrieveById(prodId);
                    carrello.put(prodotto, addNum);
                    if (utente != null) {
                        isCartChanged = true;
                        CarrelloDAO.doSave(carrello, prodotto, addNum);

                    }
                }

            } else {
                String removeNum = request.getParameter("removeNum");
                if (removeNum != null) {
                    int addNum;
                    try {
                        addNum = Integer.parseInt(removeNum);

                    } catch (NumberFormatException e) {
                        throw new MyServletException("Id prodotto non valido");
                    }
                    Carrello.ProdottoQuantita prodQuant = carrello.get(prodId);
                    if (prodQuant != null) {
                        if (addNum > 0 && addNum <= prodQuant.getQuantita()) {
                            prodQuant.setQuantita(prodQuant.getQuantita() - addNum);
                            if (utente != null) {
                                isCartChanged = true;
                                CarrelloDAO.removeQuantita(carrello, addNum, prodId);
                            }
                        }
                    }

                    if (prodQuant.getQuantita() <= 0) {
                        carrello.remove(prodQuant.getProdotto().getId());
                        if (utente != null) {
                            isCartChanged = true;
                            CarrelloDAO.removeProdById(carrello, prodId);
                        }
                    }
                }
            }
        }

        String all = request.getParameter("rimuovi-all");
        if (all != null) {
            Collection<Carrello.ProdottoQuantita> list = carrello.getProdotti();
            ArrayList<Carrello.ProdottoQuantita> lis = new ArrayList(list);
            if (utente != null) {
                isCartChanged = true;
                CarrelloDAO.doDeleteAll(carrello);
            }
            for (int i = 0; i < lis.size(); i++) {
                carrello.remove(lis.get(i).getProdotto().getId());
            }
        }
//        if(isCartChanged) { // se sono state gia' apportate delle modifiche nel carrello, quando ricarica la pagina mi resetta la servle, cosi' rimuove i getResponse in memoria, nel senso che altrimenti quando ricarico la pagina mi raddoppia la quantita' senza questo controllo
//            isCartChanged = false;
//            response.sendRedirect(request.getContextPath() + "/results/carrello.jsp");
//            return;
//        }
//

        RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/results/carrello.jsp");
        dispatcher.forward(request, response);

    }
}