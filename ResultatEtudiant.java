
public class ResultatEtudiant {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Veuillez fournir une moyenne en argument.");
            return;
        }

        double moyenne;

        try {
            moyenne = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir une moyenne valide.");
            return;
        }

        if (moyenne < 0 || moyenne > 20) {
            System.out.println("Moyenne invalide ! Elle doit être comprise entre 0 et 20.");
        }

        else if (moyenne < 10) {
            System.out.println("Résultat : Ajourné");
        }
        else if (moyenne < 12) {
            System.out.println("Résultat : Passable");
        }
        else if (moyenne < 14) {
            System.out.println("Résultat : Assez bien");
        }
        else if (moyenne < 16) {
            System.out.println("Résultat : Bien");
        }
        else {
            System.out.println("Résultat : Très bien");
        }
    }
}
