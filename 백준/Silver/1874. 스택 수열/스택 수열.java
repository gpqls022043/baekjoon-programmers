import java.util.Scanner;

public class Main {

    static int[] stack;
    static int top;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int num = 1;
        stack = new int[n];
        top = -1;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int target = sc.nextInt();

            while (num <= target) {
                stack[++top] = num++;
                sb.append("+\n");
            }

            if (top >= 0 && stack[top] == target) {
                top--;
                sb.append("-\n");
            } else {
                System.out.println("NO");
                return;
            }

        }

        System.out.println(sb);
    }
}