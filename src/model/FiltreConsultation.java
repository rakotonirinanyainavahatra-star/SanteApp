package model;

public class FiltreConsultation {

    private Medecin medecin;
    private Patient patient;
    private EtablissementMedical etablissement;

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

    public FiltreConsultation() {
    }
    
    public FiltreConsultation(Medecin medecin, Patient patient, EtablissementMedical etablissement) {
        setMedecin(medecin);
        setPatient(patient);
        setEtablissement(etablissement);
    }
}
