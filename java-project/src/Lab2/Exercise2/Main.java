package Lab2.Exercise2;

public class Main {
    public static void main(String[] args) {
        Count o = new Count();
        String str = "hello world, hello java, hello programming";
        String part = "hello";
        int countI = o.countI(str, part);
        int countM = o.countM(str, part);
        System.out.println("Count by indexOf: " + countI);
        System.out.println("Count by Matcher: " + countM);
    }
}