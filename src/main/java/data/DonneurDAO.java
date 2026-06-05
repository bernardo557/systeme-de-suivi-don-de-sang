package data;

import model.Donneur;
import model.TypeDeSang;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DonneurDAO {

    public boolean ajouterDonneur(Donneur donneur) {

        String sql = "INSERT INTO donneur\n" + "(nom,sexe,age,profession,email,telephone,groupe_sanguin)\n" +
                "VALUES (?,?,?,?,?,?,?)";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donneur.getNom());
            ps.setString(2, donneur.getSexe());
            ps.setInt(3, donneur.getAge());
            ps.setString(4, donneur.getProfession());
            ps.setString(5, donneur.getEmail());
            ps.setString(6, donneur.getTelephone());
            ps.setString(7, donneur.getGroupeSanguin().toString());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
            return false;
        }
    }
    public List<Donneur> getTousLesDonneurs() {

        List<Donneur> liste = new ArrayList<>();

        String sql = "SELECT * FROM donneur";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Donneur d = new Donneur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("sexe"),
                        rs.getInt("age"),
                        rs.getString("profession"),
                        rs.getString("email"),
                        rs.getString("telephone"),
                        TypeDeSang.valueOf(
                                rs.getString("groupe_sanguin")

                        )
                );
                d.setDateEnregistrement(
                        rs.getString("date_enregistrement")
                );
                liste.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
    public boolean supprimerDonneur(int id) {

        String sql = "DELETE FROM donneur WHERE id = ?";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
    public boolean modifierDonneur(Donneur donneur) {

        String sql = "UPDATE donneur SET nom=?, email=?, telephone=?, groupe_sanguin=? WHERE id=?";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donneur.getNom());
            ps.setString(2, donneur.getEmail());
            ps.setString(3, donneur.getTelephone());
            ps.setString(4, donneur.getGroupeSanguin().toString());
            ps.setInt(5, donneur.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Donneur> rechercherParNom(String nom) {

        List<Donneur> liste = new ArrayList<>();

        String sql =
                "SELECT * FROM donneur WHERE nom LIKE ?";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nom + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Donneur d = new Donneur(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("sexe"),
                        rs.getInt("age"),
                        rs.getString("profession"),
                        rs.getString("email"),
                        rs.getString("telephone"),
                        TypeDeSang.valueOf(
                                rs.getString("groupe_sanguin")
                        )
                );

                liste.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
    public int getNombreTotalDonneurs() {

        String sql = "SELECT COUNT(*) FROM donneur";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    public int getNombreParGroupe(String groupe) {

        String sql =
                "SELECT COUNT(*) FROM donneur WHERE groupe_sanguin = ?";

        try (Connection con = BaseDeDonnees.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, groupe);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}



