package service;
import model.Don;
import java.util.ArrayList;
import java.util.List;
public class GestionDon {
    private List<Don> dons;
    public GestionDon() {
        dons = new ArrayList<>();
    }
    public void enregistrerDon(Don don) {
        dons.add(don);
    }
    public void afficherDons() {
        for (Don d : dons) {
            System.out.println(d);
        }
    }
}
