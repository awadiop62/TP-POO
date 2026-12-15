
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
        String typeClient = args[3];

        nom = normaliserNomProduit(nom);
        typeClient = typeClient.trim();

        double tauxRemiseClient = determinerTauxRemiseClient(typeClient);

        if (!verifierDonnees(nom, prix, quantite, tauxRemiseClient)) {

            System.out.println("Erreur : données invalides.");
            return;
        }

        afficherFacture(nom, prix, quantite, typeClient);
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


    public static double calculerMontantInitial(
            double prix, int quantite) {

        return prix * quantite;
    }


    public static double determinerTauxRemiseCommerciale(
            double montant) {

        if (montant < 25000) {

            return 0;

        } else if (montant < 50000) {

            return 5;

        } else if (montant < 100000) {

            return 10;

        } else {

            return 15;
        }
    }


    public static double determinerTauxRemiseClient(
            String typeClient) {

        if (typeClient.equalsIgnoreCase("Standard")) {

            return 0;

        } else if (typeClient.equalsIgnoreCase("Fidele")) {

            return 5;

        } else if (typeClient.equalsIgnoreCase("Premium")) {

            return 10;

        } else {

            return -1;
        }
    }


    public static double calculerRemise(
            double montant, double taux) {

        return montant * taux / 100;
    }


    public static void afficherFacture(
            String nom, double prix,
            int quantite, String typeClient) {

        double montantInitial =
                calculerMontantInitial(prix, quantite);

        double tauxCommercial =
                determinerTauxRemiseCommerciale(montantInitial);

        double tauxClient =
                determinerTauxRemiseClient(typeClient);

        double remiseCommerciale =
                calculerRemise(montantInitial, tauxCommercial);

        double remiseClient =
                calculerRemise(montantInitial, tauxClient);

        double totalRemises =
                remiseCommerciale + remiseClient;

        double montantFinal =
                montantInitial - totalRemises;

        System.out.println("========== FACTURE ==========");

        System.out.println("Produit : " + nom);
        System.out.println("Prix unitaire : " + prix + " FCFA");
        System.out.println("Quantité : " + quantite);
        System.out.println("Type de client : " + typeClient);

        System.out.println("-----------------------------");

        System.out.println("Montant initial : "
                + montantInitial + " FCFA");

        System.out.println("Taux remise commerciale : "
                + tauxCommercial + " %");

        System.out.println("Remise commerciale : "
                + remiseCommerciale + " FCFA");

        System.out.println("Taux remise client : "
                + tauxClient + " %");

        System.out.println("Remise client : "
                + remiseClient + " FCFA");

        System.out.println("Total des remises : "
                + totalRemises + " FCFA");

        System.out.println("-----------------------------");

        System.out.println("Montant final à payer : "
                + montantFinal + " FCFA");

        System.out.println("=============================");
    }
}
