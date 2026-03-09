package Lab2.Exercise1;

public class Main {
    public static void main(String[] args) {
        String ip = "163.121.12.30";
        IPSpliter o = new IPSpliter();
        String[] result = o.split(ip);
        System.out.println("By split:");
        for (String s : result) {
            System.out.println(s);
        }
        System.out.println("By tokenizer:");
        String[] result2 = o.tokenizer(ip);
        for (String s : result2) {
            System.out.println(s);
        }}
}