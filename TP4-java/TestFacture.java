public class TestFacture {

    public static void afficher(String titre, Facture f) {

        System.out.println("=== " + titre + " ===");
        System.out.println("Montant initial    : " + f.calculerMontantInitial());
        System.out.println("Remise commerciale : " + f.calculerRemiseCommerciale());
        System.out.println("Remise client      : " + f.calculerRemiseClient());
        System.out.println("Total des remises  : " + f.calculerTotalRemises());
        System.out.println("Montant final      : " + f.calculerMontantFinal());
    }

    public static void main(String[] args) {

        Produit produit1 = new Produit("Sac", 25000, 2);
        Client client1 = new Client("Fidele");
        Facture facture1 = new Facture(client1, produit1);

        Produit produit2 = new Produit("Telephone", 60000, 1);
        Client client2 = new Client("Premium");
        Facture facture2 = new Facture(client2, produit2);

        afficher("Facture 1", facture1);
        afficher("Facture 2", facture2);

        // Mission 4.5 : on modifie le produit, pas la facture
        produit1.setQuantite(3);

        System.out.println("\n>>> Apres setQuantite(3) sur produit1 <<<");
        afficher("Facture 1", facture1);
        afficher("Facture 2", facture2);
    }
}