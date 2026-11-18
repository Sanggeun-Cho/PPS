import java.io.*;
import java.util.StringTokenizer;

public class P1946 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for(int t = 1; t <= T; t++){
            int N = Integer.parseInt(br.readLine());
            sb.append("#").append(t).append("\n");
            String line = "";

            for(int n = 0; n < N; n++){
                st = new StringTokenizer(br.readLine());

                String str = st.nextToken();
                int count = Integer.parseInt(st.nextToken());
             
                for(int i = 0; i < count; i++){
                    line += str;

                    if(line.length() == 10) {
                        sb.append(line).append("\n");
                        line = "";
                    }
                }
            }
            
            sb.append(line).append("\n");
        }
        System.out.println(sb);
    }
}