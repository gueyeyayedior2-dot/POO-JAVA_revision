package service;

import dao.SouscriptionDAO;
import models.Abonnement;
import models.Souscription;
import util.AbonnementDejaSouscritException;
import util.LimiteAbonnementException;
import util.UsagerInexistantException;

import java.util.ArrayList;
import java.util.List;

public class GestionSouscriptions {

    private static final int LIMITE = 5;

    private ArrayList<Souscription> souscriptions = new ArrayList<>();
    private GestionUsagers gestionUsagers;
    private SouscriptionDAO dao = new SouscriptionDAO();

    public GestionSouscriptions(GestionUsagers gestionUsagers, GestionAbonnements gestionAbonnements) {
        this.gestionUsagers = gestionUsagers;


        for (String[] ligne : dao.listerTous()) {
            Abonnement ab = gestionAbonnements.rechercherParCode(ligne[1]);
            if (ab != null) {
                souscriptions.add(new Souscription(ligne[0], ab));
            }
        }
    }

    public void souscrire(String idUsager, Abonnement ab)
            throws UsagerInexistantException, AbonnementDejaSouscritException, LimiteAbonnementException {

        if (gestionUsagers.rechercher(idUsager) == null) {
            throw new UsagerInexistantException("Aucun usager avec l'id : " + idUsager);
        }
        if (ab == null) {
            throw new IllegalArgumentException("Abonnement introuvable.");
        }


        List<Abonnement> existants = abonnementsUsager(idUsager);

        for (Abonnement a : existants) {
            if (a.getCode().equals(ab.getCode())) {
                throw new AbonnementDejaSouscritException("Cet usager a déjà souscrit à " + ab.getCode());
            }
        }
        if (existants.size() >= LIMITE) {
            throw new LimiteAbonnementException("Un usager ne peut pas avoir plus de " + LIMITE + " abonnements.");
        }

        dao.ajouter(idUsager, ab.getCode());                 // base de données
        souscriptions.add(new Souscription(idUsager, ab));   // liste
    }

    public List<Abonnement> abonnementsUsager(String idUsager) {
        List<Abonnement> resultat = new ArrayList<>();
        for (Souscription s : souscriptions) {
            if (s.getIdUsager().equals(idUsager)) {
                resultat.add(s.getAbonnement());
            }
        }
        return resultat;
    }

    public int nombreTotalSouscriptions() {
        return souscriptions.size();
    }

    // Somme des prix payés (remise étudiant incluse)
    public double totalRevenuActuel() {
        double total = 0;
        for (Souscription s : souscriptions) {
            total += s.getAbonnement().getPrixFinal();
        }
        return total;
    }
}
