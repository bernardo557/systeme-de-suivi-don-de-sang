package ui;

import data.UtilisateurDAO;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LoginView extends Stage {

    public LoginView() {

        setTitle("Connexion");

        TextField txtLogin =
                new TextField();

        PasswordField txtPassword =
                new PasswordField();

        Button btnConnexion =
                new Button("Connexion");

        btnConnexion.setOnAction(e -> {

            UtilisateurDAO dao =
                    new UtilisateurDAO();

            if (dao.authentifier(
                    txtLogin.getText(),
                    txtPassword.getText())) {

                MainApp app = new MainApp();

                Stage stage = new Stage();

                app.afficherMenuPrincipal(stage);

                try {
                    app.afficherMenuPrincipal(stage);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                close();

            } else {

                Alert alert =
                        new Alert(
                                Alert.AlertType.ERROR);

                alert.setContentText(
                        "Identifiants incorrects");

                alert.showAndWait();
            }
        });

        GridPane root =
                new GridPane();

        root.setPadding(
                new Insets(15));

        root.setHgap(10);
        root.setVgap(10);

        root.add(
                new Label("Login"),
                0,
                0);

        root.add(
                txtLogin,
                1,
                0);

        root.add(
                new Label("Mot de passe"),
                0,
                1);

        root.add(
                txtPassword,
                1,
                1);

        root.add(
                btnConnexion,
                1,
                2);

        setScene(
                new Scene(root, 300, 180));
    }
}
