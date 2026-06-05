package ui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        LoginView login = new LoginView();
        login.show();
    }

    public void afficherMenuPrincipal(Stage stage) {

        Button btnAjouter = new Button("Ajouter un donneur");
        Button btnAfficher = new Button("Afficher les donneurs");
        Button btnDashboard = new Button("Dashboard");
        Button btnQuitter = new Button("Quitter");

        btnAjouter.setOnAction(e -> {
            FenetreAjoutDonneur fenetre =
                    new FenetreAjoutDonneur();
            fenetre.show();
        });

        btnAfficher.setOnAction(e -> {
            FenetreListeDonneurs fenetre =
                    new FenetreListeDonneurs();
            fenetre.show();
        });

        btnDashboard.setOnAction(e -> {
            DashboardView dashboard =
                    new DashboardView();
            dashboard.show();
        });

        btnQuitter.setOnAction(e -> stage.close());

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                btnAjouter,
                btnAfficher,
                btnDashboard,
                btnQuitter
        );

        Scene scene = new Scene(root, 500, 350);

        stage.setTitle("Système de Don de Sang");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}