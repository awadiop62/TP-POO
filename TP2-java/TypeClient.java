
public class TypeClient {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Veuillez saisir un type de client.");
            return;
        }

        String typeClient = args[0];

        switch (typeClient) {

            case "Standard":
                System.out.println("Type de client : Standard");
                System.out.println("Taux de remise : 0 %");
                break;

            case "Fidele":
                System.out.println("Type de client : Fidèle");
                System.out.println("Taux de remise : 5 %");
                break;

            case "Premium":
                System.out.println("Type de client : Premium");
                System.out.println("Taux de remise : 10 %");
                break;

            default:
                System.out.println("Type de client inconnu !");
                break;
        }
    }
}
