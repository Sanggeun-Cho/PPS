import java.io.*;
import java.util.*;

public class P15650 {
    static int N, M;
    static int[] arr;
    static boolean[] visited;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        arr = new int[M];
        visited = new boolean[N + 1];
        
        dfs(1, 0);

        System.out.println(sb);
    }

    private static void dfs(int num, int cnt) {
        if(cnt == M) {
            for(int i = 0; i < M; i++){
                sb.append(arr[i]).append(" ");
            }
            sb.append("\n");
            return;
        }

        for(int i = num; i <= N; i++){
            if(!visited[i]) {
                visited[i] = true;
                arr[cnt] = i;
                dfs(i + 1, cnt + 1);
                visited[i] = false;
            }
        }
    }
}