import java.io.*;
import java.util.StringTokenizer;

public class P14510 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for(int t = 1; t <= T; t++){
            sb.append("#").append(t).append(" ");

            int N = Integer.parseInt(br.readLine());

            st = new StringTokenizer(br.readLine());
            int[] trees = new int[N];
            int max = 0;
            for(int i = 0; i < N; i++){
                trees[i] = Integer.parseInt(st.nextToken());
                if(trees[i] > max) max = trees[i];
            }

            int days = 0;
            int[] remain = {0, 0}; // 1일, 2일
            for(int i = 0; i < N; i++){
                trees[i] = max - trees[i];

                days += (trees[i] / 3) * 2;
                trees[i] %= 3;

                if(trees[i] == 1) remain[0]++;
                else if(trees[i] == 2) remain[1]++;
            }

            if(remain[0] > remain[1]) days += 2 * remain[0] - 1;
            else {
                days += 2 * remain[0];

                int diff = remain[1] - remain[0];
                if(diff % 2 == 0) days += (diff / 2) + 1;
                else days += diff / 2;
            }

            sb.append(days).append("\n");
        }

        System.out.println(sb);
    }
}
