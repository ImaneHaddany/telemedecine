package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    protected void handleLoginButtonAction(javafx.event.ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Vérification simple (plus tard, on vérifiera avec la base de données)
        if (!username.isEmpty() && !password.isEmpty()) {
            try {
                // On prépare la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard.fxml"));
                Parent root = loader.load();

                // On récupère le contrôleur du Dashboard pour lui envoyer le nom
                DashboardController dashboardController = loader.getController();
                dashboardController.setUsername(username);

                // On change la scène
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root, 600, 400));
                stage.setTitle("Télémédecine - Tableau de Bord");
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Erreur lors du chargement de la page !");
            }
        } else {
            System.out.println("Veuillez remplir tous les champs !");
            // Optionnel : afficher une alerte pop-up ici
        }
    }
}