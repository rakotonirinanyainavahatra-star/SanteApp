package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import util.UtilDB;

public class Specialite {
    
    private int id;
    private String libelle;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Specialite() {

    }

    public Specialite(int id,  String libelle) {
        setId(id);
        setLibelle(libelle);
    }

    public Specialite(String libelle) {
        setLibelle(libelle);
    }

    public static List<Specialite> findAll() throws Exception{

        
        List<Specialite> result = new ArrayList<>();
        String sql = "select id, libelle from specialites";

        try {
            Connection connexion = UtilDB.getConnexion();
            
            Statement statement = connexion.createStatement();
            
            
            try (ResultSet resultSet = statement.executeQuery(sql)){
                
                int id;
                String libelle;
                
                while (resultSet.next()) {

                    id = resultSet.getInt("id");
                    libelle = resultSet.getString("libelle");
                    
                    Specialite s = new Specialite(id ,libelle);
                    result.add(s);
                }
                
            } catch (Exception e) {
                System.err.println("Erreur d'affichage des Specialites");
                throw e;
            }
            finally {
                connexion.close();
                statement.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;

    }

    public List<Specialite> findById() throws Exception{

        String sql = "select id, libelle from specialites"
                    +"where id=?";
        List<Specialite> result = new ArrayList<>();

        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)){

                ps.setInt(1, getId());
    
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        result.add(new Specialite(rs.getInt("id"), rs.getString("libelle")));
                    }
                }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public void saveMedecinSpecialite(Connection connexion, int idMedecin, int idSpecialite) throws Exception {
        String sqlLien = "INSERT INTO medecin_specialite (id_medecin, id_specialite) VALUES (?, ?)";

        try (PreparedStatement ps = connexion.prepareStatement(sqlLien)) {
            ps.setInt(1, idMedecin);
            ps.setInt(2, idSpecialite);
            ps.executeUpdate();
        }
    }
}
