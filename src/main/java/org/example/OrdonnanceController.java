package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;

public class OrdonnanceController {

    @FXML
    private Label patientLabel;
    @FXML
    private TextField nomMedocField;
    @FXML
    private TextField dosageField;
    @FXML
    private ListView<Medicament> listeMedocs;

    // Méthode pour recevoir le nom du patient depuis le Dashboard
    public void setPatient(String nomPatient) {
        patientLabel.setText(nomPatient);
    }

    @FXML
    protected void handleAjouterMedoc() {
        String nom = nomMedocField.getText();
        String dosage = dosageField.getText();

        if (!nom.isEmpty() && !dosage.isEmpty()) {
            listeMedocs.getItems().add(new Medicament(nom, dosage));
            nomMedocField.clear();
            dosageField.clear();
        }
    }

    @FXML

    protected void handleGenererPDF(ActionEvent event) {
        try {
            // On récupère le nom du patient
            String patient = patientLabel.getText();

            // On prépare le texte
            StringBuilder contenu = new StringBuilder();
            contenu.append("=== ORDONNANCE MÉDICALE ===\n");
            contenu.append("Patient : ").append(patient).append("\n\n");
            contenu.append("Médicaments prescrits :\n");

            for (Medicament medoc : listeMedocs.getItems()) {
                contenu.append("- ").append(medoc.getNom()).append(" | Dosage : ").append(medoc.getDosage()).append("\n");
            }

            contenu.append("\nGénéré le : ").append(java.time.LocalDate.now());

            // On écrit dans un fichier (qui sera créé dans le dossier de votre projet)
            java.nio.file.Path chemin = java.nio.file.Paths.get("Ordonnance_" + patient.replace(" ", "_") + ".txt");
            java.nio.file.Files.writeString(chemin, contenu.toString());

            // On affiche l'alerte de succès
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText("Ordonnance générée !");
            alert.setContentText("Le fichier a été sauvegardé ici :\n" + chemin.toAbsolutePath());
            alert.showAndWait();

            // On ferme la fenêtre après génération
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Erreur lors de la sauvegarde du fichier.");
            alert.showAndWait();
        }
    }

    @FXML
    protected void handleFermer(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    @FXML
    public void initialize() {
        // On personnalise l'affichage de chaque ligne de la liste
        listeMedocs.setCellFactory(param -> new ListCell<Medicament>() {
            @Override
            protected void updateItem(Medicament item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    // On crée un conteneur horizontal pour le texte et le bouton
                    HBox hbox = new HBox(10);
                    Label label = new Label(item.toString());
                    Button btnSupprimer = new Button("X");
                    btnSupprimer.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

                    // Action quand on clique sur "X"
                    btnSupprimer.setOnAction(e -> {
                        listeMedocs.getItems().remove(item);
                    });

                    hbox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
                    HBox.setHgrow(label, Priority.ALWAYS); // Le texte prend toute la place
                    hbox.getChildren().addAll(label, btnSupprimer);

                    setGraphic(hbox);
                    setText(null);
                }
            }
        });
    }
}