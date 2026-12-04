import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        for (int i = 0; i < x; i++) {
            char[] arr = new char[50];
            arr = sc.next().toCharArray();
            parentheses(arr);
        }
    }

    static void parentheses(char[] arr) {
        int n = arr.length;
        char[] stack = new char[n];
        int stack_cnt = 1;

        stack[0] = arr[0];
        for (int i = 1; i < n; i++) {
            if (stack_cnt >= n) break;

            stack[i] = arr[stack_cnt];

            if (i == 0) {
                stack_cnt++;
                continue;
            }


            if (vps(stack[i - 1], stack[i])) {
                stack[i - 1] = ' ';
                stack[i] = ' ';
                i -= 2;
            }

            stack_cnt++;
        }

        if (stack[0] == ' ') {
            System.out.println("YES");
            return;
        } else {
            System.out.println("NO");
            return;
        }
    }

    static boolean vps(char c1, char c2) {
        if (c1 == '(' && c2 == ')') return true;
        else return false;
    }
}