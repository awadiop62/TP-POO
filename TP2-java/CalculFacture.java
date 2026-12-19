
public class CalculFacture {

    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Erreur : veuillez fournir exactement 4 arguments.");
            return;
        }

        String nomProduit = args[0];
        double prixUnitaire;
        int quantite;
        String typeClient = args[3];

        try {
            prixUnitaire = Double.parseDouble(args[1]);
            quantite = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : le prix ou la quantité est invalide.");
            return;
        }

        if (prixUnitaire <= 0) {
            System.out.println("Erreur : le prix doit être strictement positif.");
            return;
        }

        if (quantite <= 0) {
            System.out.println("Erreur : la quantité doit être strictement positive.");
            return;
        }

        if (!typeClient.equals("Standard")
                && !typeClient.equals("Fidele")
                && !typeClient.equals("Premium")) {

            System.out.println("Erreur : type de client inconnu.");
            return;
        }

        double montantInitial = prixUnitaire * quantite;

        double tauxRemiseCommerciale;

        if (montantInitial < 25000) {
            tauxRemiseCommerciale = 0;
        } else if (montantInitial < 50000) {
            tauxRemiseCommerciale = 5;
        } else if (montantInitial < 100000) {
            tauxRemiseCommerciale = 10;
        } else {
            tauxRemiseCommerciale = 15;
        }

        double tauxRemiseClient;

        switch (typeClient) {

            case "Standard":
                tauxRemiseClient = 0;
                break;

            case "Fidele":
                tauxRemiseClient = 5;
                break;

            case "Premium":
                tauxRemiseClient = 10;
                break;

            default:
                tauxRemiseClient = 0;
        }

        double remiseCommerciale =
                montantInitial * tauxRemiseCommerciale / 100;

        double remiseSupplementaire =
                montantInitial * tauxRemiseClient / 100;

        double totalRemises =
                remiseCommerciale + remiseSupplementaire;

        double montantFinal = montantInitial - totalRemises;

        System.out.println("Nom du produit : " + nomProduit);
        System.out.println("Prix unitaire : " + prixUnitaire + " FCFA");
        System.out.println("Quantite : " + quantite);
        System.out.println("Type de client : " + typeClient);

        System.out.println("Montant initial : " + montantInitial + " FCFA");

        System.out.println("Remise commerciale : "
                + tauxRemiseCommerciale + " %");

        System.out.println("Montant remise commerciale : "
                + remiseCommerciale + " FCFA");

        System.out.println("Remise supplementaire : "
                + tauxRemiseClient + " %");

        System.out.println("Montant remise supplementaire : "
                + remiseSupplementaire + " FCFA");

        System.out.println("Total des remises : "
                + totalRemises + " FCFA");


        System.out.println("MONTANT FINAL A PAYER : "
                + montantFinal + " FCFA");

    }
}
