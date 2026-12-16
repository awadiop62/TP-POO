public class GestionFacture {

    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Erreur : quatre arguments sont nécessaires.");
            System.out.println("Utilisation : java GestionFacture nom prix quantite typeClient");
            return;
        }

        String nom = args[0];
        double prix = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);

        nom = normaliserNomProduit(nom);

        // Le constructeur de Client supprime déjà les espaces du type
        Client client = new Client(args[3]);

        double tauxRemiseClient = client.determinerTauxRemise();

        if (!verifierDonnees(nom, prix, quantite, tauxRemiseClient)) {

            System.out.println("Erreur : données invalides.");
            return;
        }

        Produit produit = new Produit(nom, prix, quantite);

        Facture facture = new Facture(client, produit);

        afficherFacture(facture);
    }


    public static String normaliserNomProduit(String nom) {

        return nom.trim();
    }


    public static boolean verifierDonnees(
            String nom, double prix,
            int quantite, double tauxRemiseClient) {

        return !nom.isEmpty()
                && prix > 0
                && quantite > 0
                && tauxRemiseClient >= 0;
    }


    public static void afficherFacture(Facture facture) {

        Produit produit = facture.getProduit();
        Client client = facture.getClient();

        System.out.println("========== FACTURE ==========");

        System.out.println("Produit : " + produit.getNom());
        System.out.println("Prix unitaire : "
                + produit.getPrixUnitaire() + " FCFA");
        System.out.println("Quantité : " + produit.getQuantite());
        System.out.println("Type de client : " + client.getTypeClient());

        System.out.println("-----------------------------");

        System.out.println("Montant initial : "
                + facture.calculerMontantInitial() + " FCFA");

        System.out.println("Taux remise commerciale : "
                + facture.determinerTauxRemiseCommerciale() + " %");

        System.out.println("Remise commerciale : "
                + facture.calculerRemiseCommerciale() + " FCFA");

        System.out.println("Taux remise client : "
                + client.determinerTauxRemise() + " %");

        System.out.println("Remise client : "
                + facture.calculerRemiseClient() + " FCFA");

        System.out.println("Total des remises : "
                + facture.calculerTotalRemises() + " FCFA");

        System.out.println("-----------------------------");

        System.out.println("Montant final à payer : "
                + facture.calculerMontantFinal() + " FCFA");

        System.out.println("=============================");
    }
}