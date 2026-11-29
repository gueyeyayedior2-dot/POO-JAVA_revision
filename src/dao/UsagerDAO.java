package dao;

import models.Usager;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class UsagerDAO {

    public void ajouter(Usager u) {
        String sql = "INSERT INTO usager (numero_id, nom, email, age) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNumeroId());
            ps.setString(2, u.getNom());
            ps.setString(3, u.getEmail());
            ps.setInt(4, u.getAge());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    public List<Usager> listerTous() {
        List<Usager> liste = new ArrayList<>();
        String sql = "SELECT * FROM usager";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Usager(rs.getString("numero_id"), rs.getString("nom"),
                        rs.getString("email"), rs.getInt("age")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
        return liste;
    }
}
