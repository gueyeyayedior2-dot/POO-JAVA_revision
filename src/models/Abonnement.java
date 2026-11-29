package models;

public abstract class Abonnement {

    private String code;
    private double prix;
    private int dureeJours;

    public Abonnement(String code, double prix, int dureeJours) {
        setCode(code);
        setPrix(prix);
        setDureeJours(dureeJours);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code ne doit pas être vide.");
        }
        this.code = code.trim();
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix <= 0) {
            throw new IllegalArgumentException("Le prix doit être supérieur à 0.");
        }
        this.prix = prix;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(int dureeJours) {
        if (dureeJours < 7) {
            throw new IllegalArgumentException("La durée doit être d'au moins 7 jours.");
        }
        this.dureeJours = dureeJours;
    }

    // Prix réellement payé (l'abonnement étudiant le modifie avec la remise)
    public double getPrixFinal() {
        return prix;
    }


    public abstract String getType();

    @Override
    public String toString() {
        return "[" + getType() + "] code=" + code + ", prix=" + prix
                + " FCFA, durée=" + dureeJours + " jours";
    }
}
