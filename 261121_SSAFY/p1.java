import java.io.*;
import java.util.*;

class p1{
 public static void main(String args[]) throws Exception {
	 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	 StringBuilder sb = new StringBuilder();
	 
	 int T = Integer.parseInt(br.readLine());
	 
	 for(int t = 1; t <= T; t++) {
		 StringTokenizer st = new StringTokenizer(br.readLine());
		 int A = Integer.parseInt(st.nextToken());
		 int B = Integer.parseInt(st.nextToken());
		 int C = A + B;
		 
		 int Aper = removeZero(A);
		 int Bper = removeZero(B);
		 int Cper = removeZero(C);
		 
		 int answer = Aper + Bper;
		 
		 if(answer == Cper) answer += 1000000;
		 
		 sb.append("#").append(t).append(" ").append(answer).append("\n");
	 }
	 
	 System.out.println(sb);
 }
 
 private static int removeZero(int num) {
	 String strNum = num + "";
	 
	 String returnStr = "";
	 for(int i = 0; i < strNum.length(); i++) {
		 char c = strNum.charAt(i);
		 
		 if(c == '0') continue;
		 returnStr += c;
	 }
	 
	 return Integer.parseInt(returnStr);
 }
}