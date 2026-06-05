package service;
import model.Receveur;
import java.util.ArrayList;
import java.util.List;
public class GestionReceveur {
    private List<Receveur> receveurs;

    public GestionReceveur() {
        receveurs = new ArrayList<>();
    }

    public void ajouterReceveur(Receveur r) {
        receveurs.add(r);
    }

    public void afficherReceveurs() {
        for (Receveur r : receveurs) {
            System.out.println(r);
        }
    }
}

