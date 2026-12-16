package model;

import java.sql.*;

import java.util.List;
import java.util.ArrayList;

import util.UtilDB;

public class EtablissementMedical {
    
    private int id;
    private String libelle;

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public EtablissementMedical() {

    }

    public EtablissementMedical(int id, String libelle){
        setId(id);
        setLibelle(libelle);
    }

    public EtablissementMedical(String libelle){
        setLibelle(libelle);
    }

    public static List<EtablissementMedical> findAll() throws Exception{

        String sql = "SELECT id, libelle FROM etablissement_medical";
        List<EtablissementMedical> result = new ArrayList<>();

        try (Connection connexion = UtilDB.getConnexion();
             Statement statement = connexion.createStatement();
             ResultSet rs = statement.executeQuery(sql)){
            
            while (rs.next()) {
                result.add(new EtablissementMedical(rs.getInt("id"), rs.getString("libelle")));
            }
        }
        return result;
    }

    public void findById() throws Exception {
        String sql = "SELECT id, libelle FROM etablissement_medical WHERE ID = ?";

        try (Connection connexion = UtilDB.getConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
    
            ps.setInt(1, getId());
    
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    setLibelle(rs.getString("libelle"));
                }
            }
        }
    }
}
