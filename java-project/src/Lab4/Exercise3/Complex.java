package Lab4.Exercise3;

public interface Complex<T> {

    T getReal();

    T getImaginary();

    Complex<T> add(Complex<T> z);

    Complex<T> subtract(Complex<T> z);

}

