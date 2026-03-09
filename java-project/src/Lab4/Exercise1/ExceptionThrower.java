package Lab4.Exercise1;

public class ExceptionThrower {

    public void methodOne(int value) throws MyCustomException {
        if (value < 0) {
            throw new MyCustomException("methodOne: value cannot be negative");
        }
        System.out.println("methodOne executed successfully with value = " + value);
    }

    public void methodTwo(String text) throws MyCustomException {
        if (text == null || text.isEmpty()) {
            throw new MyCustomException("methodTwo: text cannot be null or empty");
        }
        System.out.println("methodTwo executed successfully with text = " + text);
    }

    public void methodThree(int divisor) throws MyCustomException {
        if (divisor == 0) {
            throw new MyCustomException("methodThree: divisor cannot be zero");
        }
        System.out.println("methodThree executed successfully, 100 / " + divisor +
                " = " + (100 / divisor));
    }
}