package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.Node;
import javafx.stage.Stage;

public class SalleAttenteController {

    @FXML
    private ListView<String> listeAttente;

    public void afficherPatients() {
        // Ici, on met des fausses données pour l'instant
        listeAttente.getItems().addAll(
                "Imrane (Arrivé à 09:45)",
                "Sarah (Arrivée à 10:15)"
        );
    }

    @FXML
    protected void handleRetour(ActionEvent event) {
        // Pour faire simple, on ferme juste la fenêtre actuelle
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}