public class GestionFacture {
    public static void main(String[] args) {
        System.out.println("Donner le nom de votre produit : " + args[0]);
        double prix = Double.parseDouble(args[1]);
        System.out.println("Donner le prix unitaire : " + prix);
        int quantite = Integer.parseInt(args[2]);
        System.out.println("Donner la quantite : " + quantite);
        double montant = prix * quantite;
        System.out.println("Le nom du produit est : " + args[1] + ", son prix unitaire est : " + prix
                + ", la quantite est : " + quantite + ", le montant total est : " + montant);

    }
}
