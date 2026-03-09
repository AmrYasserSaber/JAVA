package LAB3.Exercise2;

public class Main {
    public static void main(String[] args) {
        double a = 1;
        double b = -3;
        double c = 2;
        Roots r = new Roots();
        Double[] coefficients = {b, c};
        System.out.println("Roots are: " + r.apply(a, coefficients));
    }
}