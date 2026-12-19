public class Calcul {
    public static void main(String[] args) {
        double a = 10, b = 3;
        double somme, soustraction, multiplication, reste;
        double division;
        somme = a + b;
        soustraction = a - b;
        multiplication = a * b;
        division = a / b;
        reste = a % b;
        System.out.println("La somme de " + a + " et " + b + " est : " + somme);
        System.out.println("La soustraction de " + a + " et " + b + " est : " + soustraction);
        System.out.println("La multiplication de " + a + " et " + b + " est : " + multiplication);
        System.out.println("La division de " + a + " et " + b + " est : " + division);
        System.out.println("Le reste de la division de " + a + " et " + b + " est : " + reste);
    }

}
