package ui;

import data.DonneurDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Donneur;

import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;

import javafx.scene.control.TextField;

public class FenetreListeDonneurs extends Stage {

    public FenetreListeDonneurs() {

        setTitle("Liste des donneurs");

        TableView<Donneur> table = new TableView<>();

        Button btnSupprimer = new Button("Supprimer");

        Button btnModifier = new Button("Modifier");

        TextField txtRecherche =
                new TextField();

        txtRecherche.setPromptText(
                "Rechercher par nom"
        );

        Button btnRecherche =
                new Button("Rechercher");

        Button btnActualiser =
                new Button("Actualiser");

        TableColumn<Donneur, Integer> colId =
                new TableColumn<>("ID");
        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<Donneur, String> colNom = new TableColumn<>("Nom");

        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Donneur,String> colSexe = new TableColumn<>("sexe");
        colSexe.setCellValueFactory(
                new PropertyValueFactory<>("sexe"));

        TableColumn<Donneur,Integer> colAge = new TableColumn<>("age");
        colAge.setCellValueFactory(
                new PropertyValueFactory<>("age"));

        TableColumn<Donneur,String> colProfession = new TableColumn<>("profession");

        colProfession.setCellValueFactory(
                new PropertyValueFactory<>("profession"));

        TableColumn<Donneur, String> colEmail =
                new TableColumn<>("Email");
        colEmail.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        TableColumn<Donneur, String> colTel =
                new TableColumn<>("Téléphone");
        colTel.setCellValueFactory(
                new PropertyValueFactory<>("telephone"));

        TableColumn<Donneur, String> colGroupe =
                new TableColumn<>("Groupe sanguin");
        colGroupe.setCellValueFactory(
                new PropertyValueFactory<>("groupeSanguin"));

        TableColumn<Donneur, String> colDate =
                new TableColumn<>("Date");

        colDate.setCellValueFactory(
                new PropertyValueFactory<>(
                        "dateEnregistrement"
                )
        );

        table.getColumns().addAll(
                colId,
                colNom,
                colSexe,
                colAge,
                colProfession,
                colEmail,
                colTel,
                colGroupe,
                colDate

        );

        DonneurDAO dao = new DonneurDAO();

        ObservableList<Donneur> donneurs =
                FXCollections.observableArrayList(
                        dao.getTousLesDonneurs()
                );

        table.setItems(donneurs);

        btnRecherche.setOnAction(e -> {

            DonneurDAO daoRecherche =
                    new DonneurDAO();

            ObservableList<Donneur> resultat =
                    FXCollections.observableArrayList(
                            daoRecherche.rechercherParNom(
                                    txtRecherche.getText()
                            )
                    );

            table.setItems(resultat);
        });

        btnActualiser.setOnAction(e -> {

            DonneurDAO daoActualiser =
                    new DonneurDAO();

            table.setItems(
                    FXCollections.observableArrayList(
                            daoActualiser.getTousLesDonneurs()
                    )
            );
        });
        btnModifier.setOnAction(e -> {

            Donneur selection =
                    table.getSelectionModel()
                            .getSelectedItem();

            if (selection != null) {

                FenetreModifierDonneur fenetre =
                        new FenetreModifierDonneur(
                                selection
                        );

                fenetre.show();
            }
        });

        btnSupprimer.setOnAction(e -> {

            Donneur selection =
                    table.getSelectionModel().getSelectedItem();

            if (selection == null) {

                Alert alert =
                        new Alert(Alert.AlertType.WARNING);

                alert.setTitle("Attention");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Veuillez sélectionner un donneur."
                );

                alert.showAndWait();
                return;
            }

            Alert confirmation =
                    new Alert(Alert.AlertType.CONFIRMATION);

            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText(null);
            confirmation.setContentText(
                    "Supprimer ce donneur ?"
            );

            if (confirmation.showAndWait().get()
                    == ButtonType.OK) {

                DonneurDAO Dao = new DonneurDAO();

                if (dao.supprimerDonneur(selection.getId())) {

                    table.getItems().remove(selection);

                    Alert succes =
                            new Alert(Alert.AlertType.INFORMATION);

                    succes.setTitle("Succès");
                    succes.setHeaderText(null);
                    succes.setContentText(
                            "Donneur supprimé avec succès."
                    );

                    succes.showAndWait();
                }
            }
        });
        HBox recherche = new HBox(10);
        recherche.getChildren().addAll(
                txtRecherche,
                btnRecherche,
                btnActualiser
        );

        HBox boutons = new HBox(10);
        boutons.getChildren().addAll(
                btnModifier,
                btnSupprimer
        );

        VBox root = new VBox(10);
        root.getChildren().addAll(
                recherche,
                table,
                boutons
        );

        Scene scene = new Scene(root, 800, 400);

        setScene(scene);

    }
}
