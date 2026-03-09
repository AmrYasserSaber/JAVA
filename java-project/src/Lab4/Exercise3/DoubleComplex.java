package Lab4.Exercise3;


public class DoubleComplex implements Complex<Double> {

    private final double real;
    private final double imaginary;

    public DoubleComplex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public Double getReal() {
        return real;
    }

    @Override
    public Double getImaginary() {
        return imaginary;
    }

    @Override
    public Complex<Double> add(Complex<Double> z) {
        return new DoubleComplex(
                this.real + z.getReal(),
                this.imaginary + z.getImaginary()
        );
    }

    @Override
    public Complex<Double> subtract(Complex<Double> z) {
        return new DoubleComplex(
                this.real - z.getReal(),
                this.imaginary - z.getImaginary()
        );
    }


    @Override
    public String toString() {
        String sign = imaginary >= 0 ? "+" : "-";
        return real + " " + sign + " " + Math.abs(imaginary) + "i";
    }
}

