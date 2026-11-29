package service;

import dao.UsagerDAO;
import models.Usager;

import java.util.ArrayList;
import java.util.List;

public class GestionUsagers {

    private ArrayList<Usager> usagers = new ArrayList<>();
    private UsagerDAO dao = new UsagerDAO();

    public GestionUsagers() {
        usagers.addAll(dao.listerTous());
    }

    public void ajouterUsager(Usager u) {
        if (u == null) {
            throw new IllegalArgumentException("L'usager est null.");
        }

        if (rechercher(u.getNumeroId()) != null) {
            throw new IllegalArgumentException("Ce numéro d'identifiant existe déjà.");
        }
        dao.ajouter(u);
        usagers.add(u);
    }


    public Usager rechercher(String id) {
        for (Usager u : usagers) {
            if (u.getNumeroId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    // Cherche les usagers dont le nom contient le mot
    public List<Usager> rechercherParNom(String mot) {
        List<Usager> resultat = new ArrayList<>();
        for (Usager u : usagers) {
            if (u.getNom().toLowerCase().contains(mot.toLowerCase())) {
                resultat.add(u);
            }
        }
        return resultat;
    }

    // Liste des emails, sans doublon
    public List<String> listerEmails() {
        List<String> emails = new ArrayList<>();
        for (Usager u : usagers) {
            if (!emails.contains(u.getEmail())) {
                emails.add(u.getEmail());
            }
        }
        return emails;
    }

    public List<Usager> listerTous() {
        return new ArrayList<>(usagers);
    }
}
