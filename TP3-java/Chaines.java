
public class Chaines {

    public static void main(String[] args) {

        String texte = args[0];

        System.out.println("Texte initial : " + texte);
        System.out.println("Longueur initiale : " + texte.length());
        System.out.println("En majuscules : " + texte.toUpperCase());
        String texteNettoye = texte.trim();
        System.out.println("Texte nettoye : " + texteNettoye);
        System.out.println("Longueur : " + texteNettoye.length());
        System.out.println("En minuscules : " + texteNettoye.toLowerCase());
        System.out.println("Premier caractere : " + texteNettoye.charAt(0));
        System.out.println("Dernier caractere : " +
                texteNettoye.charAt(texteNettoye.length() - 1));
        System.out.println("Quatre premiers caracteres : " +
                texteNettoye.substring(0, 4));
        System.out.println("Contient Java : " +
                texteNettoye.contains("Java"));

    String typeClient1 = "Premium";
    String typeClient2 = "premium";

    System.out.println("Avec equals : " +
        typeClient1.equals(typeClient2));

    System.out.println("Avec equalsIgnoreCase : " +
        typeClient1.equalsIgnoreCase(typeClient2));

    }    
}
