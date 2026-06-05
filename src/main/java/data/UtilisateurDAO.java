package data;

import java.sql.*;

public class UtilisateurDAO {

    public boolean authentifier(
            String login,
            String motDePasse) {

        String sql =
                "SELECT * FROM utilisateur WHERE login=? AND mot_de_passe=?";

        try (Connection con =
                     BaseDeDonnees.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, motDePasse);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}
