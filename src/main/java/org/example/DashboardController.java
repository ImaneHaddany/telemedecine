package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private TableView<RendezVous> tableViewRdv;
    @FXML private TableColumn<RendezVous, String> colPatient;
    @FXML private TableColumn<RendezVous, String> colMedecin;
    @FXML private TableColumn<RendezVous, String> colDate;
    @FXML private TableColumn<RendezVous, String> colStatut;
    @FXML private TableColumn<RendezVous, Void> colActions;

    @FXML private TextField searchField;
    @FXML private ComboBox<String> filterComboBox;

    // La liste principale qui contient TOUTES les données
    private ObservableList<RendezVous> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // 1. Lier les colonnes aux propriétés de la classe RendezVous
        colPatient.setCellValueFactory(new PropertyValueFactory<>("patient"));
        colMedecin.setCellValueFactory(new PropertyValueFactory<>("medecin"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateHeure"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // 2. Remplir la liste principale avec des données de test
        masterData.addAll(
                new RendezVous("Imrane", "Dr. Martin", "12/12/2026 10:00", "En attente"),
                new RendezVous("Sarah", "Dr. Dupont", "12/12/2026 11:30", "En consultation"),
                new RendezVous("Ali", "Dr. Martin", "13/12/2026 09:00", "Terminé")
        );

        // 3. Créer la liste filtrée
        FilteredList<RendezVous> filteredData = new FilteredList<>(masterData, p -> true);

        // 4. Lier la liste filtrée au tableau
        tableViewRdv.setItems(filteredData);

        // 5. Configurer la ComboBox
        filterComboBox.getItems().setAll("Tous", "En attente", "En consultation", "Terminé");
        filterComboBox.setValue("Tous");

        // 6. Logique de filtrage
        Runnable updateFilter = () -> {
            String searchText = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
            String selectedStatus = filterComboBox.getValue();

            filteredData.setPredicate(rdv -> {
                boolean matchesSearch = rdv.getPatient().toLowerCase().contains(searchText);
                boolean matchesStatus = selectedStatus == null || selectedStatus.equals("Tous") || rdv.getStatut().equals(selectedStatus);
                return matchesSearch && matchesStatus;
            });
        };

        // 7. Écouter les changements pour déclencher le filtre
        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateFilter.run());
        filterComboBox.valueProperty().addListener((obs, oldVal, newVal) -> updateFilter.run());

        // 8. Configuration de la colonne d'actions (le bouton "Appeler")
        colActions.setCellFactory(param -> new TableCell<RendezVous, Void>() {
            private final Button btnAppeler = new Button("Appeler");

            {
                btnAppeler.setOnAction(event -> {
                    RendezVous rdv = getTableView().getItems().get(getIndex());
                    rdv.setStatut("En consultation");
                    tableViewRdv.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    RendezVous rdv = getTableView().getItems().get(getIndex());
                    if ("En attente".equals(rdv.getStatut())) {
                        setGraphic(btnAppeler);
                    } else {
                        setGraphic(null);
                    }
                }
            }
        });
    }

    public void setUsername(String username) {
        welcomeLabel.setText("Connecté : " + username);
    }

    @FXML
    protected void handleLogout() {
        System.out.println("Déconnexion demandée");
    }

    @FXML
    protected void handleSalleAttente(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/salle_attente.fxml"));
            Parent root = loader.load();
            SalleAttenteController controller = loader.getController();
            controller.afficherPatients();

            Stage stage = new Stage();
            stage.setTitle("Salle d'attente");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void handleOrdonnance(ActionEvent event) {
        RendezVous rdvSelectionne = tableViewRdv.getSelectionModel().getSelectedItem();
        if (rdvSelectionne == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Attention");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez sélectionner un rendez-vous dans le tableau d'abord !");
            alert.showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ordonnance.fxml"));
            Parent root = loader.load();
            OrdonnanceController controller = loader.getController();
            controller.setPatient(rdvSelectionne.getPatient());

            Stage stage = new Stage();
            stage.setTitle("Ordonnance");
            stage.setScene(new Scene(root, 500, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void handleNouveauRdv(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/nouveau_rdv.fxml"));
            Parent root = loader.load();
            NouveauRdvController controller = loader.getController();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Nouveau Rendez-vous");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(((Node) event.getSource()).getScene().getWindow());
            dialogStage.setScene(new Scene(root, 300, 250));

            dialogStage.showAndWait();

            RendezVous resultat = controller.getNouveauRdv();
            if (resultat != null) {
                masterData.add(resultat); // Ajout dans la liste principale
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}