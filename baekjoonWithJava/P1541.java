import java.io.*;
import java.util.regex.Pattern;

public class P1541 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();
        
        String[] minusSplit = line.split("-");

        int answer = 0;

        for(int i = 0; i < minusSplit.length; i++) {
            String str = minusSplit[i];

            if(str.contains("+")) {
                String[] plusSplit = str.split(Pattern.quote("+"));

                int sum = 0;
                for(String num : plusSplit) {
                    sum += Integer.parseInt(num);
                }

                minusSplit[i] = sum + "";
            }

            if(i == 0) answer += Integer.parseInt(minusSplit[i]);
            else answer -= Integer.parseInt(minusSplit[i]);
        }

        System.out.println(answer);
    }
}
