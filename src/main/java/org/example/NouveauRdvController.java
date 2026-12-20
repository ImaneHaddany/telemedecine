package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NouveauRdvController {

    @FXML
    private TextField nomPatientField;
    @FXML
    private TextField nomMedecinField;
    @FXML
    private DatePicker datePicker;

    // Une variable pour stocker le résultat et le renvoyer au Dashboard
    private RendezVous nouveauRdv = null;

    @FXML
    protected void handleAnnuler(ActionEvent event) {
        // Ferme la fenêtre sans rien faire
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void handleEnregistrer(ActionEvent event) {
        String patient = nomPatientField.getText();
        String medecin = nomMedecinField.getText();
        String date = (datePicker.getValue() != null) ? datePicker.getValue().toString() : "Date inconnue";

        if (!patient.isEmpty() && !medecin.isEmpty()) {
            // On crée le nouvel objet
            nouveauRdv = new RendezVous(patient, medecin, date, "En attente");

            // On ferme la fenêtre
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
    }

    // Méthode pour récupérer le résultat depuis le Dashboard
    public RendezVous getNouveauRdv() {
        return nouveauRdv;
    }
}