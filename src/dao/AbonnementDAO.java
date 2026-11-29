package dao;

import models.Abonnement;
import models.AbonnementAnnuel;
import models.AbonnementEtudiant;
import models.AbonnementMensuel;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class AbonnementDAO {

    public void ajouter(Abonnement ab) {
        String sql = "INSERT INTO abonnement (code, type, prix, duree_jours, remise) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ab.getCode());
            ps.setString(2, ab.getType());
            ps.setDouble(3, ab.getPrix());
            ps.setInt(4, ab.getDureeJours());

            if (ab instanceof AbonnementEtudiant) {
                ps.setDouble(5, ((AbonnementEtudiant) ab).getRemise());
            } else {
                ps.setNull(5, Types.DOUBLE);
            }
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    public List<Abonnement> listerTous() {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT * FROM abonnement";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String code = rs.getString("code");
                String type = rs.getString("type");
                double prix = rs.getDouble("prix");
                int duree = rs.getInt("duree_jours");
                double remise = rs.getDouble("remise");

                if (type.equals("MENSUEL")) {
                    liste.add(new AbonnementMensuel(code, prix));
                } else if (type.equals("ANNUEL")) {
                    liste.add(new AbonnementAnnuel(code, prix));
                } else {
                    liste.add(new AbonnementEtudiant(code, prix, duree, remise));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
        return liste;
    }
}
