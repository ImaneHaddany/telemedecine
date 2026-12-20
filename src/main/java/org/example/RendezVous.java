package org.example;
import javafx.scene.Node;

public class RendezVous {
    private String patient;
    private String medecin;
    private String dateHeure;
    private String statut; // "En attente", "Confirmé", "Terminé"

    public RendezVous(String patient, String medecin, String dateHeure, String statut) {
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
        this.statut = statut;
    }

    // Getters et Setters obligatoires pour le TableView
    public String getPatient() { return patient; }
    public void setPatient(String patient) { this.patient = patient; }

    public String getMedecin() { return medecin; }
    public void setMedecin(String medecin) { this.medecin = medecin; }

    public String getDateHeure() { return dateHeure; }
    public void setDateHeure(String dateHeure) { this.dateHeure = dateHeure; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}