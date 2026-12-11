import java.io.*;
import java.util.*;

public class P1764 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 듣도 못한
        int M = Integer.parseInt(st.nextToken()); // 보도 못한

        Set<String> set = new HashSet<>();

        for(int i = 0; i < N; i++){
            set.add(br.readLine());
        }
        
        List<String> result = new ArrayList<>();

        for(int i = 0; i < M; i++){
            String s = br.readLine();
            
            if(set.contains(s)) result.add(s);
        }

        sb.append(result.size()).append("\n");
        Collections.sort(result);
        for(String str : result) {
            sb.append(str).append("\n");
        }

        System.out.println(sb);
    }
}
