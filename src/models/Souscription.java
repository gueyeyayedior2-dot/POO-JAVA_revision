package models;


public class Souscription {

    private String idUsager;
    private Abonnement abonnement;

    public Souscription(String idUsager, Abonnement abonnement) {
        this.idUsager = idUsager;
        this.abonnement = abonnement;
    }

    public String getIdUsager() {

        return idUsager;
    }

    public Abonnement getAbonnement() {

        return abonnement;
    }
}
