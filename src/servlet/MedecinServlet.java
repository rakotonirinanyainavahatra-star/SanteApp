package servlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.Medecin;
import model.Specialite;
import model.FiltreMedecin;

public class MedecinServlet extends HttpServlet{
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        String dateNaissance = req.getParameter("naissance_date");
        String lieuNaissance = req.getParameter("naissance_lieu");
        String genre = req.getParameter("genre");
        String[] idSpecialites = req.getParameterValues("specialite");

        List<Specialite> medecinSpecialites = new ArrayList<>();
        if (idSpecialites != null) {
            for (String idSpecialite : idSpecialites) {
                medecinSpecialites.add(new Specialite(Integer.parseInt(idSpecialite), null));
            }
        }

        try {
            Date dateObj = new SimpleDateFormat("yyyy-MM-dd").parse(dateNaissance.trim());

            Medecin m = new Medecin(nom, prenom, dateObj, lieuNaissance, genre, medecinSpecialites);
            m.save();
        } catch (ParseException | NumberFormatException e) {
            throw new ServletException("Erreur de format dans les champs du formulaire", e);
        } catch (Exception e) {
            throw new ServletException("Erreur lors de l'enregistrement du médecin", e);
        }

        resp.sendRedirect(req.getContextPath() + "/medecin?action=S");   // retour au formulaire
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String idParam = req.getParameter("id");


        List<Specialite> specialites = null;
        if ("S".equals(action)) {
            try {
                specialites = Specialite.findAll();
                
            } catch (Exception e) {
                throw new ServletException("aucun specialite enregistrer");
            }
            req.setAttribute("specialites", specialites);
            req.getRequestDispatcher("/medecin/list.jsp").forward(req, resp);
        }
        else if ("f".equals(action)) {
            try {
                int id = Integer.parseInt(idParam);
                Medecin medecin = new Medecin(id);
            
                medecin.findById();
            
                req.setAttribute("medecin", medecin);
                req.getRequestDispatcher("/medecin/fiche.jsp").forward(req, resp);
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "id invalide");
            } catch (Exception e) {
                throw new ServletException("Erreur chargement de la fiche médecin", e);
            }
            return;
        }
        else {
            String nom = req.getParameter("name");
            String[] idFiltres = req.getParameterValues("specialite");

            List<Integer> medecinSpecialites = new ArrayList<>();
            if (idFiltres != null) {
                for (String idFiltre : idFiltres) {
                    medecinSpecialites.add(Integer.parseInt(idFiltre.trim()));
                }
            }
            
            try {
                FiltreMedecin filtre = new FiltreMedecin(nom, medecinSpecialites);

                List<Medecin> medecins = Medecin.findWithFilter(filtre);
                
                req.setAttribute("specialites", Specialite.findAll());
                req.setAttribute("medecins", medecins);
                
                req.getRequestDispatcher("/medecin/list.jsp").forward(req, resp);

            } catch (ParseException | NumberFormatException e) {
                throw new ServletException("Erreur de format dans les champs du formulaire", e);
            } catch (Exception e) {
                throw new ServletException("Erreur lors de l'enregistrement du médecin", e);
            }
        }
    }
}
