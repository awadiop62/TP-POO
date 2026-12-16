
public class TestProduit {

    public static void main(String[] args) {

        Produit cahier = new Produit("Cahier", 1500, 4);

        Produit stylo = new Produit("Stylo", 500, 10);


        System.out.println("===== PRODUIT 1 =====");

        System.out.println("Nom : " + cahier.getNom());

        System.out.println("Prix unitaire : "
                + cahier.getPrixUnitaire());

        System.out.println("Quantité : "
                + cahier.getQuantite());

        System.out.println("Montant : "
                + cahier.calculerMontant());


        System.out.println("\n===== PRODUIT 2 =====");

        System.out.println("Nom : " + stylo.getNom());

        System.out.println("Prix unitaire : "
                + stylo.getPrixUnitaire());

        System.out.println("Quantité : "
                + stylo.getQuantite());

        System.out.println("Montant : "
                + stylo.calculerMontant());
                        // Modification des objets avec les setters
        cahier.setQuantite(6);
        stylo.setPrixUnitaire(600);

        System.out.println("\n===== APRES MODIFICATION =====");

        System.out.println(cahier.getNom() + " : "
                + cahier.getPrixUnitaire() + " x "
                + cahier.getQuantite() + " = "
                + cahier.calculerMontant());

        System.out.println(stylo.getNom() + " : "
                + stylo.getPrixUnitaire() + " x "
                + stylo.getQuantite() + " = "
                + stylo.calculerMontant());
    }
}
