public class Condition {
    public static void main(String[] args) {
        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;

        System.out.println("Majeur et inscrit : " + (age >= 18 && inscrit));

        System.out.println("Inscrit ou boursier : " + (inscrit || boursier));

        System.out.println("Non inscrit : " + (!inscrit));

        System.out.println("Majeur, inscrit et non boursier : " + (age >= 18 && inscrit && !boursier));
    }
}
