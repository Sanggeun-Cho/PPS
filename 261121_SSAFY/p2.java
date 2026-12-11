import java.io.*;
import java.util.*;

class p2{
 public static void main(String args[]) throws Exception {
	 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	 StringBuilder sb = new StringBuilder();
	 
	 int T = Integer.parseInt(br.readLine());
	 
	 for(int t = 1; t <= T; t++) {
		 StringTokenizer st = new StringTokenizer(br.readLine());
		 
		 int N = Integer.parseInt(st.nextToken()); // 배열 수
		 int M = Integer.parseInt(st.nextToken()); // 들어오는 거 수
		 
		 int[] memory = new int[N + 2];
		 memory[0] = 101; memory[N + 1] = 101;
		 int[] input = new int[M];
		 
		 st = new StringTokenizer(br.readLine());
		 for(int i = 0; i < M; i++) {
			 input[i] = Integer.parseInt(st.nextToken());
		 }
		 
		 for(int i = 0; i < M; i++) {
			 if(input[i] < 0) {
				 // -1 곱하고 값 찾아서 빼기
				 int target = input[i] * -1;
				 
				 for(int j = 1; j < N + 1; j++) {
					 if(memory[j] == target) memory[j] = 0;
				 }
			 }
			 else {
				 // 가장 긴 메모리
				 int storeIndex = 0;
				 int max = Integer.MIN_VALUE;
				 int ml = 1;
				 int mr = N;
				 
				 for(int j = 1; j < N + 2; j++) {
					 if(memory[j] > 0) {
						 // 있으면
						 int len = j - storeIndex - 1;
						 if(len > max) {
							 max = len;
							 ml = storeIndex + 1;
							 mr = j - 1;
						 }
						 storeIndex = j;
					 }
				 }
				 int centerIndex = ml + (mr - ml) / 2;
				 memory[centerIndex] = input[i];
			 }
		 }
		 
		 int max = Integer.MIN_VALUE;
		 int answer = 0;
		 for(int i = 1; i < N + 1; i++) {
			 if(memory[i] > max) {
				 max = memory[i];
				 answer = i;
			 }
		 }
		 
		 sb.append("#").append(t).append(" ").append(answer).append("\n");
	 }
	 
	 System.out.println(sb);
 }
}