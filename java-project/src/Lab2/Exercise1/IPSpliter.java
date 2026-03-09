package Lab2.Exercise1;

import java.util.StringTokenizer;

public class IPSpliter {
    public String[] split(String ip) {
        return ip.split("\\.");
    }
    public String[] tokenizer(String ip){
        StringTokenizer st = new StringTokenizer(ip, ".");
        String[] result = new String[st.countTokens()];
        int i = 0;
        while (st.hasMoreTokens()) {
            result[i++] = st.nextToken();
        }
        return result;
    }
}