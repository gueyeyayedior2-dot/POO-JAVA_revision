package service;

import dao.AbonnementDAO;
import models.Abonnement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionAbonnements {

    private ArrayList<Abonnement> abonnements = new ArrayList<>();
    private AbonnementDAO dao = new AbonnementDAO();


    public GestionAbonnements() {
        abonnements.addAll(dao.listerTous());
    }

    public void ajouterAbonnement(Abonnement ab) {
        if (ab == null) {
            throw new IllegalArgumentException("L'abonnement est null.");
        }

        if (rechercherParCode(ab.getCode()) != null) {
            throw new IllegalArgumentException("Ce code d'abonnement existe déjà.");
        }
        dao.ajouter(ab);
        abonnements.add(ab);
    }


    public Abonnement rechercherParCode(String code) {
        for (Abonnement ab : abonnements) {
            if (ab.getCode().equals(code)) {
                return ab;
            }
        }
        return null;
    }

    public List<Abonnement> rechercherParType(String type) {
        List<Abonnement> resultat = new ArrayList<>();
        for (Abonnement ab : abonnements) {
            if (ab.getType().equalsIgnoreCase(type)) {
                resultat.add(ab);
            }
        }
        return resultat;
    }

    public double calculerPrixMoyen() {
        if (abonnements.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (Abonnement ab : abonnements) {
            somme += ab.getPrix();
        }
        return somme / abonnements.size();
    }

    public List<Abonnement> trierParPrixAsc() {
        List<Abonnement> liste = new ArrayList<>(abonnements);
        Comparator<Abonnement> parPrix = new Comparator<Abonnement>() {
            @Override
            public int compare(Abonnement a, Abonnement b) {
                return Double.compare(a.getPrix(), b.getPrix());
            }
        };
        liste.sort(parPrix);
        return liste;
    }
}
