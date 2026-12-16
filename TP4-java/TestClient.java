public class TestClient {

    public static void tester(Client client) {

        System.out.println("[" + client.getTypeClient() + "] -> "
                + client.determinerTauxRemise());
    }

    public static void main(String[] args) {

        tester(new Client("Standard"));
        tester(new Client("Fidele"));
        tester(new Client("Premium"));
        tester(new Client("premium"));
        tester(new Client("   FIDELE  "));
        tester(new Client("VIP"));
    }
}