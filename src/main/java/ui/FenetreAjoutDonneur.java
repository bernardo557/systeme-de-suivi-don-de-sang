package ui;

import javafx.geometry.Insets;
import data.DonneurDAO;
import model.Donneur;
import model.TypeDeSang;
import javafx.scene.control.Alert;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;


public class FenetreAjoutDonneur extends Stage {

    public FenetreAjoutDonneur() {

        setTitle("Ajouter un donneur");

        Label lblNom = new Label("Nom & Prenom :");
        TextField txtNom = new TextField();

        Label lblSexe = new Label("Sexe :");

        ComboBox<String> cbSexe = new ComboBox<>();

        cbSexe.getItems().addAll(
                "Masculin",
                "Féminin"
        );
        Label lblAge =
                new Label("Age :");

        TextField txtAge = new TextField();

        Label lblProfession = new Label("Profession :");

        TextField txtProfession =
                new TextField();



        Label lblEmail = new Label("Email :");
        TextField txtEmail = new TextField();

        Label lblTel = new Label("Téléphone :");
        TextField txtTel = new TextField();

        Label lblGroupe = new Label("Groupe sanguin :");

        ComboBox<String> cbGroupe = new ComboBox<>();
        cbGroupe.getItems().addAll(
                "A_POSITIF",
                "A_NEGATIF",
                "B_POSITIF",
                "B_NEGATIF",
                "AB_POSITIF",
                "AB_NEGATIF",
                "O_POSITIF",
                "O_NEGATIF"
        );

        Button btnEnregistrer = new Button("Enregistrer");

        btnEnregistrer.setOnAction(e -> {

            if (txtNom.getText().isEmpty()
                    || txtTel.getText().isEmpty()
                    || cbGroupe.getValue() == null) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText(null);
                alert.setContentText("Veuillez remplir tous les champs obligatoires.");
                alert.showAndWait();

                return;
            }

            try {

                TypeDeSang groupe =
                        TypeDeSang.valueOf(cbGroupe.getValue());

                Donneur donneur = new Donneur(
                        txtNom.getText(),
                        txtEmail.getText(),
                        txtTel.getText(),
                        groupe
                );


                donneur.setSexe(cbSexe.getValue());
                donneur.setAge(Integer.parseInt(txtAge.getText()));
                donneur.setProfession(txtProfession.getText());


                DonneurDAO dao = new DonneurDAO();

                if (dao.ajouterDonneur(donneur)) {

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Succès");
                    alert.setHeaderText(null);
                    alert.setContentText("Donneur enregistré avec succès !");
                    alert.showAndWait();

                    txtNom.clear();
                    txtEmail.clear();
                    txtTel.clear();
                    cbGroupe.setValue(null);

                } else {

                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erreur");
                    alert.setHeaderText(null);
                    alert.setContentText("Erreur lors de l'enregistrement.");
                    alert.showAndWait();
                }

            } catch (Exception ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(10);
        root.setVgap(10);

        root.add(lblNom, 0, 0);
        root.add(txtNom, 1, 0);

        root.add(lblSexe, 0, 1);
        root.add(cbSexe, 1, 1);

        root.add(lblAge, 0, 2);
        root.add(txtAge, 1, 2);

        root.add(lblProfession, 0, 3);
        root.add(txtProfession, 1, 3);

        root.add(lblEmail, 0, 4);
        root.add(txtEmail, 1, 4);

        root.add(lblTel, 0, 5);
        root.add(txtTel, 1, 5);

        root.add(lblGroupe, 0, 6);
        root.add(cbGroupe, 1, 6);

        root.add(btnEnregistrer, 1, 7);
        Scene scene = new Scene(root, 500, 400);

        setScene(scene);
    }
}
