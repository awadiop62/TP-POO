public class Boucles {

    public static void main(String[] args) {

        System.out.println("Les nombres de 1 à 10");
        
        for (int i = 1; i <= 10; i++) {

             System.out.println(i);

        }

        System.out.println("Les nombres pairs de 2 à 20");
        
        for (int i = 2; i <= 20; i += 2) {
             System.out.println(i);
        }

        System.out.println("Les nombres de 10 à 1");
        
        int compteur = 10;


        while (compteur >= 1) {

        System.out.println(compteur);

        compteur--;

        }

        System.out.println("----------");
        
        int compteurDoWhile = 8;

        do {

        System.out.println(compteurDoWhile);

        compteurDoWhile++;

        } while (compteurDoWhile <= 5);

        System.out.println("----------");

        int nombre = Integer.parseInt(args[0]);

        int somme = 0;

         for (int i = 1; i <= nombre; i++) {

         somme = somme + i;

        }

        System.out.println("La somme est : " + somme);

    }

}