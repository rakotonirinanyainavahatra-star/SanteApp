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
import java.util.LinkedHashMap;
import java.util.Map;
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
                List<Map<String, Object>> resultats = new ArrayList<>();
                for (Consultation consultation : consultations) {
                    Map<String, Object> resultat = new LinkedHashMap<>();
                    resultat.put("date", consultation.getDate());
                    resultat.put("medecin", consultation.getMedecin() == null
                            ? null
                            : consultation.getMedecin().getNom()
                                    + (consultation.getMedecin().getPrenom() == null
                                            ? ""
                                            : " " + consultation.getMedecin().getPrenom()));
                    resultat.put("etablissement", consultation.getEtablissement() == null
                            ? null
                            : consultation.getEtablissement().getLibelle());
                    resultat.put("poids", consultation.getPoids());
                    resultat.put("temperature", consultation.getTemperature());
                    resultat.put("systole", consultation.getTensionSystol());
                    resultat.put("diastole", consultation.getTensionActol());
                    resultat.put("coeur", consultation.getBatCoeur());
                    resultat.put("symptome", consultation.getSymptome());
                    resultat.put("diagnostic", consultation.getDiagnostic());
                    resultats.add(resultat);
                }
                out.print(gson.toJson(resultats));
            }
        } catch (Exception e) {
            throw new ServletException("Erreur chargement consultation de Patient", e);
        }
        return;
    }
    else if ("A".equals(action)) {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            int idMedecin = Integer.parseInt(req.getParameter("idMedecin"));

            Medecin medecin = new Medecin();
            medecin.setId(idMedecin);

            Consultation c = new Consultation();
            c.setMedecin(medecin);

            List<Consultation> consultations = c.findByIdMedecin();

            if (consultations == null) {
                resp.setStatus(404);
                out.print("{\"success\":false,\"message\":\"Patient introuvable\"}");
            } else {
                
                List<Map<String, Object>> resultats = new ArrayList<>();
                for (Consultation consultation : consultations) {
                    Map<String, Object> resultat = new LinkedHashMap<>();
                    resultat.put("id", consultation.getId());
                    resultat.put("date", consultation.getDate());
                    resultat.put("patient", consultation.getPatient() == null ? null : consultation.getPatient().getId());
                    resultat.put("etablissement", consultation.getEtablissement() == null ? null : consultation.getEtablissement().getId());
                    resultat.put("poids", consultation.getPoids());
                    resultat.put("temperature", consultation.getTemperature());
                    resultat.put("systole", consultation.getTensionSystol());
                    resultat.put("diastole", consultation.getTensionActol());
                    resultat.put("coeur", consultation.getBatCoeur());
                    resultat.put("symptome", consultation.getSymptome());
                    resultat.put("diagnostic", consultation.getDiagnostic());
                    resultats.add(resultat);
                }
                out.print(gson.toJson(resultats));
            }
        } catch (Exception e) {
            throw new ServletException("Erreur chargement consultation de Medecin", e);
        }
        return;
    }
    else if ("f".equals(action)) {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            Integer idPatient = getOptionalId(req, "patient");
            Integer idMedecin = getOptionalId(req, "medecin");
            Integer idEtablissement = getOptionalId(req, "etablissement");

            FiltreConsultation filtre = new FiltreConsultation();
            if (idPatient != null) {
                Patient patient = new Patient();
                patient.setId(idPatient);
                filtre.setPatient(patient);
            }
            if (idMedecin != null) {
                Medecin medecin = new Medecin();
                medecin.setId(idMedecin);
                filtre.setMedecin(medecin);
            }
            if (idEtablissement != null) {
                EtablissementMedical etablissement = new EtablissementMedical();
                etablissement.setId(idEtablissement);
                filtre.setEtablissement(etablissement);
            }

            List<Consultation> consultations = Consultation.findWithFilter(filtre);
            out.print(gson.toJson(consultations));
        } catch (NumberFormatException e) {
            resp.setStatus(400);
            out.print("{\"message\":\"Identifiant de filtre invalide.\"}");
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

            afficherListe(req, resp);
        }
        catch (Exception e) {
            throw new ServletException("Erreur enregistrement consultation", e);
        }
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String action = req.getParameter("action");
        
        if ("f".equals(action)) {
            String idParameter = req.getParameter("id");
            if (idParameter == null || idParameter.trim().isEmpty()) {
                resp.sendError(400, "Identifiant de consultation manquant.");
                return;
            }

            try {
                int id = Integer.parseInt(idParameter.trim());
                Consultation consultation = Consultation.findById(id);
                if (consultation == null) {
                    resp.sendError(404, "Consultation introuvable.");
                    return;
                }

                req.setAttribute("consultation", consultation);
                req.getRequestDispatcher("/consultation/fiche.jsp").forward(req, resp);
            } catch (NumberFormatException e) {
                resp.sendError(400, "Identifiant de consultation invalide.");
            } catch (Exception e) {
                throw new ServletException("Erreur chargement de la fiche consultation", e);
            }
            return;
        }

        if ("S".equals(action)) {
            try {
                req.setAttribute("medecins", Medecin.findAll());
                req.setAttribute("patients", Patient.findAll());
                req.setAttribute("etablissements", EtablissementMedical.findAll());
                req.getRequestDispatcher("/consultation/form.jsp").forward(req, resp);
            } catch (Exception e) {
                throw new ServletException("Erreur chargement formulaire consultation", e);
            }
            return;
        }

        try {
            afficherListe(req, resp);
        } catch (Exception e) {
            throw new ServletException("Erreur chargement de la liste des consultations", e);
        }
    }

    private Integer getOptionalId(HttpServletRequest req, String parameter) {
        String value = req.getParameter(parameter);
        return value == null || value.trim().isEmpty() ? null : Integer.valueOf(value.trim());
    }

    private void afficherListe(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        req.setAttribute("medecins", Medecin.findAll());
        req.setAttribute("patients", Patient.findAll());
        req.setAttribute("etablissements", EtablissementMedical.findAll());
        req.getRequestDispatcher("/consultation/list.jsp").forward(req, resp);
    }
}
