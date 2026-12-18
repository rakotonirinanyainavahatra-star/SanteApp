package model;

import java.util.Date;
import java.util.List;

import util.UtilDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class Consultation {
    
    private int id;
    private Medecin  medecin;
    private Patient patient;
    private EtablissementMedical etablissement;
    private Date date;
    private double poids;
    private double temperature;
    private double tensionSystol;
    private double tensionActol;
    private int batCoeur;
    private String diagnostic;
    private String symptome;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public EtablissementMedical getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(EtablissementMedical etablissement) {
        this.etablissement = etablissement;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getTensionSystol() {
        return tensionSystol;
    }

    public void setTensionSystol(double tensionSystol) {
        this.tensionSystol = tensionSystol;
    }

    public double getTensionActol() {
        return tensionActol;
    }

    public void setTensionActol(double tensionActol) {
        this.tensionActol = tensionActol;
    }

    public int getBatCoeur() {
        return batCoeur;
    }

    public void setBatCoeur(int batCoeur) {
        this.batCoeur = batCoeur;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public String getSymptome() {
        return symptome;
    }

    public void setSymptome(String symptome) {
        this.symptome = symptome;
    }

    public Consultation(){

    }
    public Consultation(int id, Medecin medecin, Patient patient, EtablissementMedical etablissement, Date date,
        double poids, double temperature, double tensionSystol, double tensionActol, int batCoeur, String diagnostic, String symptome){

            setId(id);
            setMedecin(medecin);
            setPatient(patient);
            setEtablissement(etablissement);
            setDate(date);
            setPoids(poids);
            setTemperature(temperature);
            setTensionSystol(tensionSystol);
            setTensionActol(tensionActol);
            setBatCoeur(batCoeur);
            setDiagnostic(diagnostic);
            setSymptome(symptome);
    }

    public Consultation(Medecin medecin, Patient patient, EtablissementMedical etablissement, Date date,
        double poids, double temperature, double tensionSystol, double tensionActol, int batCoeur, String diagnostic, String symptome){

            setMedecin(medecin);
            setPatient(patient);
            setEtablissement(etablissement);
            setDate(date);
            setPoids(poids);
            setTemperature(temperature);
            setTensionSystol(tensionSystol);
            setTensionActol(tensionActol);
            setBatCoeur(batCoeur);
            setDiagnostic(diagnostic);
            setSymptome(symptome);
    }

    public List<Consultation> findByIdPatient() throws Exception{
        
        List<Consultation> result = new ArrayList<>();
        String sql = "SELECT id, id_medecin, id_patient, id_etablissement, date, poids, temperature, tension_systol, tension_actol, bat_coeur, diagnostic, symptome "
         + "FROM consultations WHERE id_patient = ?";
        
         try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)){

            ps.setInt(1, getPatient().getId());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    Medecin m = new Medecin();
                    m.setId(rs.getInt("id_medecin"));
                    m.findById();

                    Patient p = new Patient();
                    p.setId(rs.getInt("id_patient"));
                    p.findById();

                    EtablissementMedical etab = new EtablissementMedical();
                    etab.setId(rs.getInt("id_etablissement"));
                    etab.findById();

                    result.add(new Consultation(rs.getInt("id"), m, p, etab, rs.getDate("date"), rs.getDouble("poids"), 
                                                rs.getDouble("temperature"), rs.getDouble("tension_systol"), rs.getDouble("tension_actol"),
                                                rs.getInt("bat_coeur"), rs.getString("diagnostic"), rs.getString("symptome")));
                }
            }
            
         } catch (Exception e) {
            throw e;
         }
        return result;
    }

    public List<Consultation> findByIdMedecin() throws Exception {

        List<Consultation> result = new ArrayList<>();
        
        String sql = "SELECT id, id_patient, id_etablissement, date, poids, temperature, "
                   + "tension_systol, tension_actol, bat_coeur, diagnostic, symptome "
                   + "FROM consultations WHERE id_medecin = ?";
        
        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
            
            ps.setInt(1, getMedecin().getId());
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Patient p = new Patient();
                    p.setId(rs.getInt("id_patient"));
                
                    EtablissementMedical etab = new EtablissementMedical();
                    etab.setId(rs.getInt("id_etablissement"));
                
                    result.add(new Consultation(
                            rs.getInt("id"), getMedecin(), p, etab, rs.getDate("date"),
                            rs.getDouble("poids"), rs.getDouble("temperature"),
                            rs.getDouble("tension_systol"), rs.getDouble("tension_actol"),
                            rs.getInt("bat_coeur"), rs.getString("diagnostic"), rs.getString("symptome")));
                }
            }
        }
        return result;
    }

    public static List<Consultation> findAll() throws Exception{

        String sql = "SELECT id, id_medecin, id_patient, id_etablissement, date, poids, temperature, tension_systol, tension_actol, bat_coeur, diagnostic, symptome "
                    +"FROM consultations";
        List<Consultation> result = new ArrayList<>();
        
        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)){

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    Medecin m = new Medecin();
                    m.setId(rs.getInt("id_medecin"));
                    m.findById();

                    Patient p = new Patient();
                    p.setId(rs.getInt("id_patient"));
                    p.findById();

                    EtablissementMedical etab = new EtablissementMedical();
                    etab.setId(rs.getInt("id_etablissement"));
                    etab.findById();

                    result.add(new Consultation(rs.getInt("id"), m, p, etab, rs.getDate("date"), rs.getDouble("poids"), 
                                                rs.getDouble("temperature"), rs.getDouble("tension_systol"), rs.getDouble("tension_actol"),
                                                rs.getInt("bat_coeur"), rs.getString("diagnostic"), rs.getString("symptome")));
                }
            }
            
         } catch (Exception e) {
            throw e;
         }
        return result;
    }

    public static Consultation findById(int id) throws Exception {
         String sql = "SELECT id, id_medecin, id_patient, id_etablissement, date, poids, temperature, "
                    + "tension_systol, tension_actol, bat_coeur, diagnostic, symptome "
                    + "FROM consultations WHERE id = ?";

         try (Connection connexion = UtilDB.getConnexion();
              PreparedStatement ps = connexion.prepareStatement(sql)) {
             ps.setInt(1, id);

             try (ResultSet rs = ps.executeQuery()) {
                 if (!rs.next()) {
                     return null;
                 }

                 Medecin medecin = new Medecin();
                 medecin.setId(rs.getInt("id_medecin"));
                 medecin.findById();

                 Patient patient = new Patient();
                 patient.setId(rs.getInt("id_patient"));
                 patient.findById();

                 EtablissementMedical etablissement = new EtablissementMedical();
                 etablissement.setId(rs.getInt("id_etablissement"));
                 etablissement.findById();

                 return new Consultation(
                         rs.getInt("id"), medecin, patient, etablissement, rs.getDate("date"),
                         rs.getDouble("poids"), rs.getDouble("temperature"),
                         rs.getDouble("tension_systol"), rs.getDouble("tension_actol"),
                         rs.getInt("bat_coeur"), rs.getString("diagnostic"),
                         rs.getString("symptome"));
             }
         }
    }

    public static List<Consultation> findWithFilter(FiltreConsultation filtre) throws Exception {
         StringBuilder sql = new StringBuilder(
                 "SELECT id, id_medecin, id_patient, id_etablissement, date, poids, temperature, "
               + "tension_systol, tension_actol, bat_coeur, diagnostic, symptome FROM consultations");
         List<String> conditions = new ArrayList<>();
         List<Integer> ids = new ArrayList<>();

         if (filtre != null && filtre.getMedecin() != null) {
             conditions.add("id_medecin = ?");
             ids.add(filtre.getMedecin().getId());
         }
         if (filtre != null && filtre.getPatient() != null) {
             conditions.add("id_patient = ?");
             ids.add(filtre.getPatient().getId());
         }
         if (filtre != null && filtre.getEtablissement() != null) {
             conditions.add("id_etablissement = ?");
             ids.add(filtre.getEtablissement().getId());
         }
         if (!conditions.isEmpty()) {
             sql.append(" WHERE ").append(String.join(" AND ", conditions));
         }

         List<Consultation> result = new ArrayList<>();
         try (Connection connexion = UtilDB.getConnexion();
              PreparedStatement ps = connexion.prepareStatement(sql.toString())) {
             for (int i = 0; i < ids.size(); i++) {
                 ps.setInt(i + 1, ids.get(i));
             }

             try (ResultSet rs = ps.executeQuery()) {
                 while (rs.next()) {
                     Medecin medecin = new Medecin();
                     medecin.setId(rs.getInt("id_medecin"));
                     medecin.findById();

                     Patient patient = new Patient();
                     patient.setId(rs.getInt("id_patient"));
                     patient.findById();

                     EtablissementMedical etablissement = new EtablissementMedical();
                     etablissement.setId(rs.getInt("id_etablissement"));
                     etablissement.findById();

                     result.add(new Consultation(
                             rs.getInt("id"), medecin, patient, etablissement, rs.getDate("date"),
                             rs.getDouble("poids"), rs.getDouble("temperature"),
                             rs.getDouble("tension_systol"), rs.getDouble("tension_actol"),
                             rs.getInt("bat_coeur"), rs.getString("diagnostic"),
                             rs.getString("symptome")));
                 }
             }
         }
         return result;
    }

    public void save() throws Exception{
        String sql = "INSERT INTO consultations (id_medecin, id_patient, id_etablissement, date, poids, temperature, tension_systol, tension_actol, bat_coeur, diagnostic, symptome) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)){

            ps.setInt(1, getMedecin().getId());
            ps.setInt(2, getPatient().getId());
            ps.setInt(3, getEtablissement().getId());
            ps.setDate(4, new java.sql.Date(getDate().getTime()));
            ps.setDouble(5, getPoids());
            ps.setDouble(6, getTemperature());
            ps.setDouble(7, getTensionSystol());
            ps.setDouble(8, getTensionActol());
            ps.setInt(9, getBatCoeur());
            ps.setString(10, getDiagnostic());
            ps.setString(11, getSymptome());

            ps.executeUpdate();
        } catch (Exception e) {
            throw e;
        }
    }
}
