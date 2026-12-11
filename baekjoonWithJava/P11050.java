import java.io.*;
import java.util.*;

public class P11050 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int answer = factorial(N) / (factorial(K) * factorial(N - K));

        System.out.println(answer);
    }

    private static int factorial(int num) {
        int answer = 1;

        for(int i = 2; i <= num; i++){
            answer *= i;
        }

        if(num == 1) return num;
        else return answer;
    }
}
