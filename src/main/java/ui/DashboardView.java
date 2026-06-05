package ui;

import data.DonneurDAO;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardView extends Stage {

    public DashboardView() {

        setTitle("Dashboard");

        DonneurDAO dao = new DonneurDAO();

        Label total = new Label(
                "Total donneurs : "
                        + dao.getNombreTotalDonneurs()
        );

        Label aPos = new Label(
                "A+ : "
                        + dao.getNombreParGroupe("A_POSITIF")
        );

        Label aNeg = new Label(
                "A- : "
                        + dao.getNombreParGroupe("A_NEGATIF")
        );

        Label bPos = new Label(
                "B+ : "
                        + dao.getNombreParGroupe("B_POSITIF")
        );

        Label bNeg = new Label(
                "B- : "
                        + dao.getNombreParGroupe("B_NEGATIF")
        );

        Label abPos = new Label(
                "AB+ : "
                        + dao.getNombreParGroupe("AB_POSITIF")
        );

        Label abNeg = new Label(
                "AB- : "
                        + dao.getNombreParGroupe("AB_NEGATIF")
        );

        Label oPos = new Label(
                "O+ : "
                        + dao.getNombreParGroupe("O_POSITIF")
        );

        Label oNeg = new Label(
                "O- : "
                        + dao.getNombreParGroupe("O_NEGATIF")
        );

        VBox root = new VBox(10);

        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                total,
                aPos,
                aNeg,
                bPos,
                bNeg,
                abPos,
                abNeg,
                oPos,
                oNeg
        );

        setScene(
                new Scene(root, 300, 300)
        );
    }
}
