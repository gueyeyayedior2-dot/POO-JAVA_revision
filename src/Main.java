import models.Abonnement;
import models.AbonnementAnnuel;
import models.AbonnementEtudiant;
import models.AbonnementMensuel;
import models.Usager;
import service.GestionAbonnements;
import service.GestionSouscriptions;
import service.GestionUsagers;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static GestionAbonnements gestionAbonnements;
    private static GestionUsagers gestionUsagers;
    private static GestionSouscriptions gestionSouscriptions;

    public static void main(String[] args) {
        try {
            gestionAbonnements = new GestionAbonnements();
            gestionUsagers = new GestionUsagers();
            gestionSouscriptions = new GestionSouscriptions(gestionUsagers, gestionAbonnements);
        } catch (Exception e) {
            System.out.println("Impossible de se connecter à la base : " + e.getMessage());
            return;
        }

        String choix = "";
        while (!choix.equals("0")) {
            afficherMenu();
            choix = sc.nextLine().trim().toLowerCase();

            try {
                switch (choix) {
                    case "1": ajouterAbonnement(); break;
                    case "2": ajouterUsager(); break;
                    case "3": souscrire(); break;
                    case "4": afficherAbonnementsUsager(); break;
                    case "5": listerUsagers(); break;
                    case "6": listerAbonnements(); break;
                    case "7": rechercherParType(); break;
                    case "8": System.out.println("Prix moyen : " + gestionAbonnements.calculerPrixMoyen() + " FCFA"); break;
                    case "9": System.out.println("Total des revenus : " + gestionSouscriptions.totalRevenuActuel() + " FCFA"
                            + " (" + gestionSouscriptions.nombreTotalSouscriptions() + " souscriptions)"); break;
                    case "0": System.out.println("Au revoir !"); break;
                    default: System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre valide.");
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void afficherMenu() {
        System.out.println("\n===== GESTION DES ABONNEMENTS =====");
        System.out.println("1. Ajouter un abonnement");
        System.out.println("2. Ajouter un usager");
        System.out.println("3. Souscrire un abonnement pour un usager");
        System.out.println("4. Afficher les abonnements d'un usager");
        System.out.println("5. Lister tous les usagers");
        System.out.println("6. Lister tous les abonnements");
        System.out.println("7. Rechercher un abonnement par type");
        System.out.println("8. Calculer le prix moyen des abonnements");
        System.out.println("9. Afficher le total des revenus");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void ajouterAbonnement() {
        System.out.print("Type (1=Mensuel, 2=Annuel, 3=Etudiant) : ");
        String type = sc.nextLine().trim();
        System.out.print("Code : ");
        String code = sc.nextLine();
        System.out.print("Prix : ");
        double prix = Double.parseDouble(sc.nextLine());

        Abonnement ab;
        if (type.equals("1")) {
            ab = new AbonnementMensuel(code, prix);
        } else if (type.equals("2")) {
            ab = new AbonnementAnnuel(code, prix);
        } else if (type.equals("3")) {
            System.out.print("Durée en jours : ");
            int duree = Integer.parseInt(sc.nextLine());
            System.out.print("Remise (0 à 50) : ");
            double remise = Double.parseDouble(sc.nextLine());
            ab = new AbonnementEtudiant(code, prix, duree, remise);
        } else {
            System.out.println("Type invalide.");
            return;
        }
        gestionAbonnements.ajouterAbonnement(ab);
        System.out.println("Abonnement ajouté.");
    }

    private static void ajouterUsager() {
        System.out.print("Numéro d'identifiant : ");
        String id = sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Email : ");
        String email = sc.nextLine();
        System.out.print("Age : ");
        int age = Integer.parseInt(sc.nextLine());

        gestionUsagers.ajouterUsager(new Usager(id, nom, email, age));
        System.out.println("Usager ajouté.");
    }

    private static void souscrire() throws Exception {
        System.out.print("Id de l'usager : ");
        String id = sc.nextLine().trim();
        System.out.print("Code de l'abonnement : ");
        String code = sc.nextLine().trim();

        Abonnement ab = gestionAbonnements.rechercherParCode(code);
        gestionSouscriptions.souscrire(id, ab);
        System.out.println("Souscription réussie.");
    }

    private static void afficherAbonnementsUsager() {
        System.out.print("Id de l'usager : ");
        String id = sc.nextLine().trim();

        if (gestionUsagers.rechercher(id) == null) {
            System.out.println("Usager introuvable.");
            return;
        }
        List<Abonnement> liste = gestionSouscriptions.abonnementsUsager(id);
        if (liste.isEmpty()) {
            System.out.println("Aucun abonnement pour cet usager.");
        }
        for (Abonnement ab : liste) {
            System.out.println(ab);
        }
    }

    private static void listerUsagers() {
        List<Usager> liste = gestionUsagers.listerTous();
        if (liste.isEmpty()) {
            System.out.println("Aucun usager.");
        }
        for (Usager u : liste) {
            System.out.println(u);
        }
    }

    private static void listerAbonnements() {
        List<Abonnement> liste = gestionAbonnements.trierParPrixAsc();
        if (liste.isEmpty()) {
            System.out.println("Aucun abonnement.");
        }
        for (Abonnement ab : liste) {
            System.out.println(ab);
        }
    }

    private static void rechercherParType() {
        System.out.print("Type (MENSUEL, ANNUEL, ETUDIANT) : ");
        String type = sc.nextLine().trim();
        List<Abonnement> liste = gestionAbonnements.rechercherParType(type);
        if (liste.isEmpty()) {
            System.out.println("Aucun abonnement de ce type.");
        }
        for (Abonnement ab : liste) {
            System.out.println(ab);
        }
    }
}