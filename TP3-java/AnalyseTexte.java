
public class AnalyseTexte {

    public static void main(String[] args) {

        String texte = args[0];

        int nombreEspaces = 0;

        for (int i = 0; i < texte.length(); i++) {

            System.out.println(texte.charAt(i));

            char caractere = texte.charAt(i);

            if (caractere == ' ') {
                nombreEspaces++;
            }
        }

        System.out.println("Nombre d'espaces : " + nombreEspaces);

    }
}
