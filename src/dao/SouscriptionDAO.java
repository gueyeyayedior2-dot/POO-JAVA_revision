package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class SouscriptionDAO {

    public void ajouter(String idUsager, String codeAbonnement) {
        String sql = "INSERT INTO souscription (id_usager, code_abonnement) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idUsager);
            ps.setString(2, codeAbonnement);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }


    public List<String[]> listerTous() {
        List<String[]> liste = new ArrayList<>();
        String sql = "SELECT id_usager, code_abonnement FROM souscription";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new String[]{rs.getString("id_usager"), rs.getString("code_abonnement")});
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
        return liste;
    }
}
