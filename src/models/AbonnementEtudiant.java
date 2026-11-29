package models;

public class AbonnementEtudiant extends Abonnement {

    private double remise;

    public AbonnementEtudiant(String code, double prix, int dureeJours, double remise) {
        super(code, prix, dureeJours);
        setRemise(remise);
    }

    public double getRemise() {

        return remise;
    }

    public void setRemise(double remise) {
        if (remise < 0 || remise > 50) {
            throw new IllegalArgumentException("La remise doit être entre 0 et 50.");
        }
        this.remise = remise;
    }


    @Override
    public double getPrixFinal() {
        return getPrix() - (getPrix() * remise / 100);
    }

    @Override
    public String getType() {
        return "ETUDIANT";
    }

    @Override
    public String toString() {
        return super.toString() + ", remise=" + remise + "%";
    }
}
