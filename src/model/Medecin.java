package model;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import util.UtilDB;

public class Medecin {

    private int id;
    private String nom;
    private String prenom;
    private Date naissanceDate;
    private String naissanceLieu;
    private String genre;
    private List<Specialite> specialites;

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

    public List<Specialite> getSpecialites() {
        return specialites;
    }

    public void setSpecialites(List<Specialite> specialites) {
        this.specialites = specialites;
    }

    public Medecin() {
    }

    public Medecin(int id) {
        setId(id);
    }

    public Medecin(int id, String nom, String prenom, Date naissanceDate, String naissanceLieu, String genre, List<Specialite> specialites) {
        
        setId(id);
        setNom(nom);
        setPrenom(prenom);
        setNaissanceDate(naissanceDate);
        setNaissanceLieu(naissanceLieu);
        setGenre(genre);
        setSpecialites(specialites);
    }

    public Medecin(String nom, String prenom, Date naissanceDate, String naissanceLieu, String genre, List<Specialite> specialites) {
        
        setNom(nom);
        setPrenom(prenom);
        setNaissanceDate(naissanceDate);
        setNaissanceLieu(naissanceLieu);
        setGenre(genre);
        setSpecialites(specialites);
    }

    public void save() throws Exception {

        String sqlMedecin = "INSERT INTO medecin (nom, prenom, naissance_date, naissance_lieu, genre) "
                          + "VALUES (?, ?, ?, ?, ?)";
        String sqlLien = "INSERT INTO medecin_specialite (id_medecin, id_specialite) VALUES (?, ?)";

        try (Connection connexion = UtilDB.getConnexion()) {
            connexion.setAutoCommit(false);

            try {
                int idMedecin;
                try (PreparedStatement ps = connexion.prepareStatement(sqlMedecin, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, getNom());
                    ps.setString(2, getPrenom());
                    ps.setDate(3, getNaissanceDate() != null
                            ? new java.sql.Date(getNaissanceDate().getTime()) : null);
                    ps.setString(4, getNaissanceLieu());
                    ps.setString(5, getGenre());
                    ps.executeUpdate();

                    try (ResultSet cles = ps.getGeneratedKeys()) {
                        if (!cles.next()) {
                            throw new SQLException("Impossible de récupérer l'id du médecin");
                        }
                        idMedecin = cles.getInt(1);
                    }
                }
                setId(idMedecin);

                List<Specialite> specialites = getSpecialites();
                if (specialites != null && !specialites.isEmpty()) {
                    try (PreparedStatement p = connexion.prepareStatement(sqlLien)) {
                        for (Specialite specialite : specialites) {
                            p.setInt(1, idMedecin);
                            p.setInt(2, specialite.getId());
                            p.addBatch();
                        }
                        p.executeBatch();
                    }
                }

                connexion.commit();

            } catch (Exception e) {
                connexion.rollback();
                throw e;
            }
        }
    }

    public List<Specialite> getSpecialitesMedecin() throws Exception {

        List<Specialite> result = new ArrayList<>();
    
        String sql = "select s.id, s.libelle "
                   + "from specialites s "
                   + "join medecin_specialite ms on ms.id_specialite = s.id "
                   + "where ms.id_medecin = ?";
    
        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
    
            ps.setInt(1, getId());
    
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new Specialite(rs.getInt("id"), rs.getString("libelle")));
                }
            }
        }
        return result;
    }

    public static List<Medecin> findAll() throws Exception {

        List<Medecin> result = new ArrayList<>();
        String sql = "select id, nom, prenom, naissance_date, naissance_lieu, genre from medecin";
    
        try (Connection connexion = UtilDB.getConnexion();
             Statement statement = connexion.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
    
            while (rs.next()) {
                result.add(new Medecin(
                        rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                        rs.getDate("naissance_date"), rs.getString("naissance_lieu"),
                        rs.getString("genre"), null));
            }
        }
    
        for (Medecin m : result) {
            m.setSpecialites(m.getSpecialitesMedecin());
        }
        return result;
    }

    public void findById() throws Exception {

        String sql = "SELECT id, nom, prenom, naissance_date, naissance_lieu, genre FROM medecin WHERE id = ?";
        boolean trouve = false;
    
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
                    trouve = true;
                }
            }
        }
    
        if (trouve) {
            setSpecialites(getSpecialitesMedecin());
        }
    }

    public static List<Medecin> findWithFilter(FiltreMedecin filtre) throws Exception {

        StringBuilder sql = new StringBuilder(
            "select distinct m.id, m.nom, m.prenom, m.naissance_date, m.naissance_lieu, m.genre "
          + "from medecin m ");

        List<String> conditions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

        List<Integer> ids = filtre.getId();
        if (ids != null && !ids.isEmpty()) {
            sql.append("join medecin_specialite ms on ms.id_medecin = m.id ");
            conditions.add("ms.id_specialite in ("
                    + String.join(",", Collections.nCopies(ids.size(), "?")) + ")");
            params.addAll(ids);
        }

        String nom = filtre.getNom();
        if (nom != null && !nom.trim().isEmpty()) {
            conditions.add("m.nom like ?");
            params.add("%" + nom.trim() + "%");
        }

        if (!conditions.isEmpty()) {
            sql.append("where ").append(String.join(" and ", conditions));
        }

        List<Medecin> result = new ArrayList<>();

        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new Medecin(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getDate("naissance_date"),
                            rs.getString("naissance_lieu"),
                            rs.getString("genre"),
                            null));
                }
            }
        }

        for (Medecin m : result) {
            m.setSpecialites(m.getSpecialitesMedecin());
        }
        return result;
    }
}