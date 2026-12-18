package servlet;

import model.Patient;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class PatientServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("D".equals(action)) {
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                boolean ok = new Patient(id).remove();

                if (ok) {
                    envoyerJson(resp, 200, true, "Patient supprimé");
                } else {
                    envoyerJson(resp, 404, false, "Patient introuvable");
                }
            } catch (NumberFormatException e) {
                envoyerJson(resp, 400, false, "id invalide");
            } catch (Exception e) {
                e.printStackTrace();
                envoyerJson(resp, 500, false, "Erreur lors de la suppression");
            }
            return;
        }

        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        String dateNaissance = req.getParameter("naissance_date");
        String lieuNaissance = req.getParameter("naissance_lieu");
        String genre = req.getParameter("genre");
        String contact = req.getParameter("contact");
        String cin = req.getParameter("cin");
        String adresse = req.getParameter("adresse");

        try {
            Date dateObj = new SimpleDateFormat("yyyy-MM-dd").parse(dateNaissance.trim());

            Integer contactVal = null;
            if (contact != null && !contact.trim().isEmpty()) {
                contactVal = Integer.valueOf(contact.trim());
            }

            Long cinVal = null;
            if(cin != null && !cin.trim().isEmpty()) {
                cinVal = Long.valueOf(cin.trim());
            }


            Patient patient = new Patient(nom, prenom, dateObj, lieuNaissance, genre, contactVal, cinVal, adresse);
            patient.save();
        } catch (ParseException | NumberFormatException e) {
            e.printStackTrace();
            throw new ServletException("Erreur de format dans les champs du formulaire", e);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Erreur lors de l'enregistrement du patient", e);
        }

        resp.sendRedirect(req.getContextPath() + "/patient");
    }

    private void envoyerJson(HttpServletResponse resp, int status, boolean success, String message)
        throws IOException {
        resp.setStatus(status);
        resp.setContentType("application/json;charset=UTF-8");
        String msg = message.replace("\\", "\\\\").replace("\"", "\\\"");
        resp.getWriter().write("{\"success\":" + success + ",\"message\":\"" + msg + "\"}");
    }

    @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    String action = req.getParameter("action");
    String idParam = req.getParameter("id");

    // 1. Fiche en page JSP : /patient?id=1&action=F
    if ("F".equals(action)) {
        try {
            int id = Integer.parseInt(idParam.trim());
            Patient patient = new Patient(id);

            if (!patient.findById()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient introuvable");
                return;
            }

            req.setAttribute("patient", patient);
            req.getRequestDispatcher("/patient/fiche.jsp").forward(req, resp);
        } catch (NumberFormatException | NullPointerException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "id invalide");
        } catch (Exception e) {
            throw new ServletException("Erreur chargement de la fiche patient", e);
        }
        return;
    }

    if (action == null && idParam != null) {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd")
                .serializeNulls()
                .create();

        try {
            int id = Integer.parseInt(idParam.trim());
            Patient p = new Patient(id);

            if (!p.findById()) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"success\":false,\"message\":\"Patient introuvable\"}");
            } else {
                out.print(gson.toJson(p));
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"success\":false,\"message\":\"id invalide\"}");
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"success\":false,\"message\":\"Erreur serveur\"}");
        }
        return;
    }

    try {
        req.setAttribute("patients", Patient.findAll());
    } catch (Exception e) {
        throw new ServletException("Erreur chargement de la liste des patients", e);
    }
    req.getRequestDispatcher("/patient/list.jsp").forward(req, resp);
}
}