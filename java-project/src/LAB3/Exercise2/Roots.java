package LAB3.Exercise2;

import java.util.function.BiFunction;

public class Roots implements BiFunction<Double, Double[], String> {
    @Override
    public String apply(Double a, Double[] coefficients) {
        double b = coefficients[0];
        double c = coefficients[1];
        double discriminant = b * b - 4 * a * c;
        double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
        double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
        return root1 + " and " + root2;
    }
}