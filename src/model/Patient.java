package model;

import util.UtilDB;

import java.sql.*;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Patient {
    
    private int id;
    private String nom;
    private String prenom;
    private Date naissanceDate;
    private String naissanceLieu;
    private String genre;
    private Integer contact;
    private Long cin;
    private String adresse;

    public Patient() {

    }

    public Patient(int id) {
        setId(id);
    }
    public Patient(int id, String nom, String prenom, Date naissanceDate, String naissanceLieu, String genre, Integer contact, Long cin, String adresse) {
        this(nom, prenom, naissanceDate, naissanceLieu, genre, contact, cin, adresse);
        setId(id);
    }

    public Patient(String nom, String prenom, Date naissance_Date, String naissanceLieu, String genre, Integer contact, Long cin, String adresse) {
        
        setNom(nom);
        setPrenom(prenom);
        setNaissanceDate(naissance_Date);
        setNaissanceLieu(naissanceLieu);
        setGenre(genre);
        setContact(contact);
        setCin(cin);
        setAdresse(adresse);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date getNaissanceDate() {
        return naissanceDate;
    }

    public void setNaissanceDate(Date naissanceDate) {
        this.naissanceDate = naissanceDate;
    }

    public String getNaissanceLieu() {
        return naissanceLieu;
    }

    public void setNaissanceLieu(String naissanceLieu) {
        this.naissanceLieu = naissanceLieu;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getContact() {
        return contact;
    }

    public void setContact(Integer contact) {
        this.contact = contact;
    }

    public Long getCin() {
        return cin;
    }

    public void setCin(Long cin) {
        this.cin = cin;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void save() throws Exception {

        String sql = "INSERT INTO patient (nom, prenom, naissance_date, naissance_lieu, genre, contact, cin, adresse) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection connexion = UtilDB.getConnexion();
            
            try (PreparedStatement ps = connexion.prepareStatement(sql)) {
                
                connexion.setAutoCommit(false);
                
                ps.setString(1, getNom());
                ps.setString(2, getPrenom());
                ps.setDate(3, getNaissanceDate() != null ? new java.sql.Date(getNaissanceDate().getTime()) : null);
                ps.setString(4, getNaissanceLieu());
                ps.setString(5, getGenre());
                ps.setInt(6, getContact());
                ps.setLong(7, getCin());
                ps.setString(8, getAdresse());

                ps.executeUpdate();
                connexion.commit();
            }catch (Exception e) {
                System.err.println("Erreur d'enregistrement de client");
                if (connexion != null) {
                    connexion.rollback();
                }
                throw e;
            }
            finally {
                connexion.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Patient> findAll() throws Exception {
        List<Patient> result = new ArrayList<>();
        String sql = "select id, nom, prenom, naissance_date, naissance_lieu, genre, contact, cin, adresse from patient";
    
        try (Connection connexion = UtilDB.getConnexion();
             Statement statement = connexion.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            
            while (rs.next()) {
                Integer contact = (Integer) rs.getObject("contact");          // null si NULL en base
                Long cin = rs.getObject("cin") != null ? rs.getLong("cin") : null;
    
                result.add(new Patient(
                        rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                        rs.getDate("naissance_date"), rs.getString("naissance_lieu"),
                        rs.getString("genre"), contact, cin, rs.getString("adresse")));
            }
        }
        return result;
    }

    public int getId_by_client() throws Exception {

        int result = 0;
        String sql = "select id from patient where nom = ? and prenom = ? and naissance_date = ? and naissance_lieu = ? and genre = ? and contact = ? and cin = ? and adresse = ?";

        try {
            Connection connexion = UtilDB.getConnexion();
            
            PreparedStatement ps = connexion.prepareStatement(sql);

            connexion.setAutoCommit(false);
                
            ps.setString(1, getNom());
            ps.setString(2, getPrenom());
            ps.setDate(3, getNaissanceDate() != null ? new java.sql.Date(getNaissanceDate().getTime()) : null);
            ps.setString(4, getNaissanceLieu());
            ps.setString(5, getGenre());
            ps.setInt(6, getContact());
            ps.setLong(7, getCin());
            ps.setString(8, getAdresse());

            try (ResultSet resultSet = ps.executeQuery()){
                if (resultSet.next()) {
                    result = resultSet.getInt("id");
                }
                
            }
            connexion.commit();

        }catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }


    public boolean remove() throws Exception {
        String sql = "delete from patient where id = ?";
        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setInt(1, getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean findById() throws Exception {

    String sql = "select id, nom, prenom, naissance_date, naissance_lieu, genre, contact, cin, adresse "
               + "from patient where id = ?";

    try (Connection connexion = UtilDB.getConnexion();
         PreparedStatement ps = connexion.prepareStatement(sql)) {

        ps.setInt(1, getId());

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                setNom(rs.getString("nom"));
                setPrenom(rs.getString("prenom"));
                setNaissanceDate(rs.getDate("naissance_date"));
                setNaissanceLieu(rs.getString("naissance_lieu"));
                setGenre(rs.getString("genre"));

                int contact = rs.getInt("contact");
                setContact(rs.wasNull() ? null : contact);

                long cin = rs.getLong("cin");
                setCin(rs.wasNull() ? null : cin);

                setAdresse(rs.getString("adresse"));
                return true;
            }
        }
    }
    return false;   // aucun patient avec cet id
}
}
