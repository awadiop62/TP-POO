public class GestionFacture {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Erreur : 4 arguments sont attendus.");
        } else {
            String produit = args[0];
            double prix = Double.parseDouble(args[1]);
            int quantite = Integer.parseInt(args[2]);
            String typeClient = args[3];

            if (prix <= 0) {
                System.out.println("Erreur : le prix unitaire doit etre strictement positif.");
            } else if (quantite <= 0) {
                System.out.println("Erreur : la quantite doit etre strictement positive.");
            } else if (!typeClient.equals("Standard") && !typeClient.equals("Fidele")
                    && !typeClient.equals("Premium")) {
                System.out.println("Erreur : type de client inconnu (Standard, Fidele ou Premium).");
            } else {
                double montantInitial = prix * quantite;

                int tauxCommercial;
                if (montantInitial < 25000) {
                    tauxCommercial = 0;
                } else if (montantInitial < 50000) {
                    tauxCommercial = 5;
                } else if (montantInitial < 100000) {
                    tauxCommercial = 10;
                } else {
                    tauxCommercial = 15;
                }

                int tauxClient;
                switch (typeClient) {
                    case "Fidele":
                        tauxClient = 5;
                        break;

                    case "Premium":
                        tauxClient = 10;
                        break;

                    default: // Standard (les types inconnus sont déjà rejetés)
                        tauxClient = 0;
                }

                double remiseCommerciale = montantInitial * tauxCommercial / 100;
                double remiseClient = montantInitial * tauxClient / 100;
                double totalRemises = remiseCommerciale + remiseClient;
                double montantFinal = montantInitial - totalRemises;

                System.out.println("============= FACTURE =============");
                System.out.println("Produit          : " + produit);
                System.out.println("Prix unitaire    : " + prix + " FCFA");
                System.out.println("Quantite         : " + quantite);
                System.out.println("Type de client   : " + typeClient);
                System.out.println("-----------------------------------");
                System.out.println("Montant initial  : " + montantInitial + " FCFA");
                System.out.println("Remise commerciale (" + tauxCommercial + " %) : " + remiseCommerciale + " FCFA");
                System.out.println("Remise supplementaire (" + tauxClient + " %) : " + remiseClient + " FCFA");
                System.out.println("Total des remises : " + totalRemises + " FCFA");
                System.out.println("-----------------------------------");
                System.out.println("MONTANT A PAYER  : " + montantFinal + " FCFA");
                System.out.println("===================================");
            }
        }
    }
}
