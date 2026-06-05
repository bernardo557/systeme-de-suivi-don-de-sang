package service;

import model.Donneur;
import model.TypeDeSang;

import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import data.BaseDeDonnees;

public class GestionDonneur {

    private List<Donneur> donneurs;

    public GestionDonneur() {
        donneurs = new ArrayList<>();
    }

    public void ajouterDonneur(Donneur d) {
        donneurs.add(d);
    }

    public void afficherDonneurs() {

        for (Donneur d : donneurs) {
            System.out.println(d);
        }
    }

    public boolean supprimerDonneur(int id) {
        Donneur d = rechercherParId(id);
        if (d != null) {
            donneurs.remove(d);
            return true;
        }
        return false;
    }
    public boolean modifierTelephone(int id, String nouveauTel) {
        Donneur d = rechercherParId(id);
        if (d != null) {
            d.setTelephone(nouveauTel);
            return true;
        }
        return false;
    }



    public Donneur rechercherParId(int id) {

        for (Donneur d : donneurs) {

            if (d.getId() == id) {
                return d;
            }
        }

        return null;
    }

    public void rechercherParGroupe(TypeDeSang groupe) {

        for (Donneur d : donneurs) {

            if (d.getGroupeSanguin() == groupe) {
                System.out.println(d);

            }
        }
    }

public void sauvegarderDansBaseDeDonnees(Donneur d) {

    try {

        Connection con = BaseDeDonnees.getConnection();

        String sql =
                "INSERT INTO donneur(nom,email,telephone,groupe_sanguin) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, d.getNom());
        ps.setString(2, d.getEmail());
        ps.setString(3, d.getTelephone());
        ps.setString(4, d.getGroupeSanguin().toString());

        ps.executeUpdate();

        System.out.println("Donneur sauvegardé dans MySQL !");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}







