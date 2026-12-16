public class Client {

    private String typeClient;

    public Client(String typeClient) {

        this.typeClient = typeClient.trim();
    }

    public String getTypeClient() {

        return typeClient;
    }

    public double determinerTauxRemise() {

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
}