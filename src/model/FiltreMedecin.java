package model;

import java.util.List;

public class FiltreMedecin {
    
    private String nom;
    private List<Integer> id;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Integer> getId() {
        return id;
    }

    public void setId(List<Integer> id){
        this.id = id;
    }

    public FiltreMedecin(String nom, List<Integer> id) {
        setNom(nom);
        setId(id);
    }
}
