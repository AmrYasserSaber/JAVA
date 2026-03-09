package Lab2.Exercise2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Count {
    public int countI(String str,String part) {
        int count = 0;
        int index = 0;
        while ((index = str.indexOf(part, index)) != -1) {
            count++;
            index += part.length();
        }
        return count;
    }
    public int countM(String str,String part) {
        Pattern pattern = Pattern.compile(Pattern.quote(part));
        Matcher matcher = pattern.matcher(str);
        return (int) matcher.results().count();
    }
}