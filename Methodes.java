
public class Methodes {

    public static void main(String[] args) {

        double montant1 = calculerMontant(1500, 4);

        System.out.println("Premier montant : " + montant1);

        double montant2 = calculerMontant(2500, 3);

        System.out.println("Deuxième montant : " + montant2);

        double remise = calculerRemise(montant1, 10);

        afficherResultat(montant1, remise);
    }

    public static double calculerMontant(double prix, int quantite) {

        return prix * quantite;
    }

    public static double calculerRemise(double montant, double taux) {

        return montant * taux / 100;
    }

    public static void afficherResultat(double montantInitial,
                                        double montantRemise) {

        double montantFinal = montantInitial - montantRemise;

        System.out.println("Montant initial : " + montantInitial);
        System.out.println("Montant de la remise : " + montantRemise);
        System.out.println("Montant final à payer : " + montantFinal);
    }
}
