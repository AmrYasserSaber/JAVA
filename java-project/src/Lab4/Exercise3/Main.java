package Lab4.Exercise3;

public class Main {
    public static void main(String[] args) {
        DoubleComplex test = new DoubleComplex(1.5,6);
        System.out.println(test);

        DoubleComplex test2 = new DoubleComplex(3,9);
        System.out.println(test2);

        System.out.println(test.add(test2).toString());
        System.out.println(test.subtract(test2).toString());
    }
}