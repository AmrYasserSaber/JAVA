package Lab4.Exercise1;

public class ExceptionDemo {
    public static void main(String[] args) {
        ExceptionThrower thrower = new ExceptionThrower();

        try {
            thrower.methodOne(-5);
        } catch (MyCustomException e) {
            System.out.println("Caught exception from methodOne: " + e.getMessage());
        } finally {
            System.out.println("Finally block after methodOne");
        }

        try {
            thrower.methodTwo("");
        } catch (MyCustomException e) {
            System.out.println("Caught exception from methodTwo: " + e.getMessage());
        } finally {
            System.out.println("Finally block after methodTwo");
        }


        try {
            thrower.methodThree(0); 
        } catch (MyCustomException e) {
            System.out.println("Caught exception from methodThree: " + e.getMessage());
        } finally {
            System.out.println("Finally block after methodThree");
        }
    }
}