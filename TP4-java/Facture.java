public class Facture {

    private Client client;
    private Produit produit;

    public Facture(Client client, Produit produit) {

        this.client = client;
        this.produit = produit;
    }

    public Client getClient() {

        return client;
    }

    public Produit getProduit() {

        return produit;
    }

    public double calculerMontantInitial() {

        return produit.calculerMontant();
    }

    public double determinerTauxRemiseCommerciale() {

        double montant = calculerMontantInitial();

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

    // Méthode privée : évite de dupliquer la formule de remise
    private double calculerRemise(double montant, double taux) {

        return montant * taux / 100;
    }

    public double calculerRemiseCommerciale() {

        return calculerRemise(calculerMontantInitial(),
                determinerTauxRemiseCommerciale());
    }

    public double calculerRemiseClient() {

        return calculerRemise(calculerMontantInitial(),
                client.determinerTauxRemise());
    }

    public double calculerTotalRemises() {

        return calculerRemiseCommerciale() + calculerRemiseClient();
    }

    public double calculerMontantFinal() {

        return calculerMontantInitial() - calculerTotalRemises();
    }
}