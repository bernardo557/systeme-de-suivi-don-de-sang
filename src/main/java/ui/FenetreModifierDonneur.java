package ui;

import data.DonneurDAO;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.Donneur;
import model.TypeDeSang;

public class FenetreModifierDonneur extends Stage {

    public FenetreModifierDonneur(Donneur donneur) {

        setTitle("Modifier un donneur");

        TextField txtNom =
                new TextField(donneur.getNom());

        TextField txtEmail =
                new TextField(donneur.getEmail());

        TextField txtTel =
                new TextField(donneur.getTelephone());

        ComboBox<TypeDeSang> cbGroupe =
                new ComboBox<>();

        cbGroupe.getItems().addAll(TypeDeSang.values());

        cbGroupe.setValue(
                donneur.getGroupeSanguin()
        );

        Button btnModifier =
                new Button("Enregistrer");

        btnModifier.setOnAction(e -> {

            donneur.setNom(
                    txtNom.getText()
            );

            donneur.setEmail(
                    txtEmail.getText()
            );

            donneur.setTelephone(
                    txtTel.getText()
            );

            donneur.setGroupeSanguin(
                    cbGroupe.getValue()
            );

            DonneurDAO dao =
                    new DonneurDAO();

            if (dao.modifierDonneur(donneur)) {

                Alert alert =
                        new Alert(
                                Alert.AlertType.INFORMATION
                        );

                alert.setContentText(
                        "Modification réussie."
                );

                alert.showAndWait();

                close();
            }
        });

        GridPane root = new GridPane();

        root.setPadding(
                new Insets(15)
        );

        root.setHgap(10);
        root.setVgap(10);

        root.add(new Label("Nom"), 0, 0);
        root.add(txtNom, 1, 0);

        root.add(new Label("Email"), 0, 1);
        root.add(txtEmail, 1, 1);

        root.add(new Label("Téléphone"), 0, 2);
        root.add(txtTel, 1, 2);

        root.add(new Label("Groupe"), 0, 3);
        root.add(cbGroupe, 1, 3);

        root.add(btnModifier, 1, 4);

        setScene(
                new Scene(root, 400, 250)
        );
    }
}