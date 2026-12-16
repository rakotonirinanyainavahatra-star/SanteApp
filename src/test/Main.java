package test;

import model.Patient;
import model.Medecin;
import model.Specialite;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date d1 = sdf.parse("1998-05-14");
            Date d2 = sdf.parse("2001-11-23");
            Date d3 = sdf.parse("1995-02-09");

            Patient p1 = new Patient("Rakoto", "Andry", d1, "Antananarivo", "M", 341234567, 101234567L, "Anosy, Antananarivo");
            Patient p2 = new Patient("Razafy", "Mirana", d2, "Fianarantsoa", "F", 341234567, 201987654L, "Amparibe, Antananarivo");
            Patient p3 = new Patient("Randria", "Tiana", d3, "Toamasina", "M", 341234567, 301456789L, "Mahamasina, Antananarivo");
    
            // p1.save();
            // p2.save();
            // p3.save();

            List<Patient> list = Patient.findAll();

            for (int i = 0; i < list.size(); i++) {
                System.out.println(list.get(i).getNom() + " | " + list.get(i).getPrenom()  + " | " + list.get(i).getNaissanceLieu()  
                + " | " + list.get(i).getGenre()  + " | " + list.get(i).getContact()  + " | " + list.get(i).getCin()  
                + " | " + list.get(i).getAdresse());
            }

            List<Specialite> specialites = Specialite.findAll();
            // for (Specialite specialite : specialites) {
            //     System.out.println(specialite.getLibelle());
            // }

            List<Specialite> s1 = new ArrayList<>();
            s1.add(specialites.get(0));
            s1.add(specialites.get(1));

            Medecin m = new Medecin("Son", "Bomboclat", d3, "Antananarivo", "F", s1);
            // m.save();

            List<Medecin> medecins = Medecin.findAll();
            for (Medecin medecin : medecins) {
                System.out.println(medecin.getNom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}