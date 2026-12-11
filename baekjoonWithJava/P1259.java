import java.io.*;

class P1259 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while(true) {
            String str = br.readLine();

            if(str.equals("0")) break;

            if(str.length() % 2 == 0) { 
                // 짝수 글자
                int middleIndex = str.length() / 2;
                String subStr1 = str.substring(0, middleIndex);
                String subStr2 = str.substring(middleIndex);
                String reversStr2 =new StringBuilder(subStr2).reverse().toString();

                if(subStr1.equals(reversStr2)) {
                        sb.append("yes").append("\n");
                } else {
                    sb.append("no").append("\n");
                }
            } else {
                // 홀수 글자
                int middleIndex = str.length() / 2;
                String subStr1 = str.substring(0, middleIndex + 1);
                String subStr2 = str.substring(middleIndex);
                String reversStr2 =new StringBuilder(subStr2).reverse().toString();

                if(subStr1.equals(reversStr2)) {
                        sb.append("yes").append("\n");
                } else {
                    sb.append("no").append("\n");
                }
            }
        }

        System.out.println(sb);
    }
}