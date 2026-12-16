package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Medecin;
import model.Patient;
import model.EtablissementMedical;
import model.Consultation;
import model.FiltreConsultation;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ConsultationServlet extends HttpServlet{

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{

    Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
    String action = req.getParameter("action");

    if ("C".equals(action)) {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            int idPatient = Integer.parseInt(req.getParameter("idPatient"));

            Patient patient = new Patient();
            patient.setId(idPatient);

            Consultation c = new Consultation();
            c.setPatient(patient);

            List<Consultation> consultations = c.findByIdPatient();

            if (consultations == null) {
                resp.setStatus(404);
                out.print("{\"success\":false,\"message\":\"Patient introuvable\"}");
            } else {
                out.print(gson.toJson(consultations));
            }
        } catch (Exception e) {
            throw new ServletException("Erreur chargement consultation", e);
        }
        return;
    }
    else if ("f".equals(action)) {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            int idPatient = Integer.parseInt(req.getParameter("patient"));
            
            Patient patient = new Patient();
            patient.setId(idPatient);

            int idMedecin = Integer.parseInt(req.getParameter("medecin"));
            Medecin medecin = new Medecin();
            medecin.setId(idMedecin);

            int idEtablissement = Integer.parseInt(req.getParameter("etablissement"));
            EtablissementMedical etablissement = new EtablissementMedical();
            etablissement.setId(idEtablissement);

            FiltreConsultation filtre = new FiltreConsultation();
            filtre.setPatient(patient);
            filtre.setMedecin(medecin);
            filtre.setEtablissement(etablissement);

            List<Consultation> consultations = Consultation.findWithFilter(filtre);

            if (consultations == null) {
                resp.setStatus(404);
                out.print("{\"success\":false,\"message\":\"Patient introuvable\"}");
            } else {
                out.print(gson.toJson(consultations));
            }

        } catch (Exception e) {
            throw new ServletException("Erreur chargement consultation", e);
        }
        return;

    }

        int idMedecin = Integer.parseInt(req.getParameter("medecin"));
        int idPatient = Integer.parseInt(req.getParameter("patient"));
        int idEtablissement = Integer.parseInt(req.getParameter("etablissement"));

        String dateStr = req.getParameter("date");

        double poids = Double.parseDouble(req.getParameter("poids"));
        double temperature = Double.parseDouble(req.getParameter("temperature"));
        double systol = Double.parseDouble(req.getParameter("systol"));
        double actol = Double.parseDouble(req.getParameter("actol"));
        int coeur = Integer.parseInt(req.getParameter("coeur"));
        String diagnostic = req.getParameter("diagnostic");
        String symptome = req.getParameter("symptome");

        try {

            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr.trim());
            
            Medecin medecin = new Medecin();
            medecin.setId(idMedecin);
            medecin.findById();

            Patient patient = new Patient();
            patient.setId(idPatient);
            patient.findById();

            EtablissementMedical etablissement = new EtablissementMedical();
            etablissement.setId(idEtablissement);
            etablissement.findById();

            Consultation consultation = new Consultation(medecin, patient, etablissement, date, poids, temperature, systol, actol, coeur, diagnostic, symptome);
            consultation.save();

            List<Consultation> cons = Consultation.findAll();
            req.setAttribute("consultations", cons);
            javax.servlet.RequestDispatcher dispatcher = req.getRequestDispatcher("/consultation/list.jsp");
            if (dispatcher == null) {
                throw new ServletException("Page /consultation/list.jsp introuvable dans l'application déployée");
            }
            dispatcher.forward(req, resp);
        }
        catch (Exception e) {
            throw new ServletException("Erreur enregistrement consultation", e);
        }
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String action = req.getParameter("action");

        if ("S".equals(action) || "F".equals(action)) {

            try {
                List<Medecin> medecins = Medecin.findAll();
                List<Patient> patients = Patient.findAll();
                List<EtablissementMedical> etablissements = EtablissementMedical.findAll();

                req.setAttribute("medecins", medecins);
                req.setAttribute("patients", patients);
                req.setAttribute("etablissements", etablissements);

                String page = "F".equals(action)
                        ? "/consultation/fiche.jsp"
                        : "/consultation/form.jsp";
                req.getRequestDispatcher(page).forward(req, resp);

            } catch (Exception e) {
                throw new ServletException("Erreur chargement formulaire consultation");
            }
        }
        
    }
}
