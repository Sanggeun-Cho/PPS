import java.io.*;
import java.util.*;

public class P4949 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input;

        // 1. 한 번만 읽어서 변수에 저장 후 종료 조건 검사
        while ((input = br.readLine()) != null && !input.equals(".")) {
            boolean isBalanced = true;

            if (!checkEndOfPoint(input)) {
                isBalanced = false;
            } else {
                Deque<Character> parenthesesStack = new ArrayDeque<>();
                for (char c : input.toCharArray()) {
                    if (c == '(' || c == '[') {
                        parenthesesStack.push(c);
                    } else if (c == ')') {
                        if (parenthesesStack.isEmpty() || parenthesesStack.pop() != '(') {
                            isBalanced = false;
                            break; // 2. main 종료(return) 대신 for문만 탈출
                        }
                    } else if (c == ']') {
                        if (parenthesesStack.isEmpty() || parenthesesStack.pop() != '[') {
                            isBalanced = false;
                            break;
                        }
                    }
                }
                if (!parenthesesStack.isEmpty()) {
                    isBalanced = false;
                }
            }

            System.out.println(isBalanced ? "yes" : "no");
        }
    }

    private static boolean checkEndOfPoint(String str) {
        return !str.isEmpty() && str.charAt(str.length() - 1) == '.';
    }
}