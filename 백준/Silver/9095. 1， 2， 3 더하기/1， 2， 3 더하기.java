import java.util.Scanner;

public class Main {

    static int[] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            dp = new int[t + 4];
            dp[0] = 0;
            dp[1] = 1;
            dp[2] = 2;
            dp[3] = 4;
            System.out.println(summation(t));
        }
    }

    static int summation(int n) {

        if (dp[n] != 0 || n < 2) {
            return dp[n];
        }

        if (n >= 4) {
            dp[n] = summation(n - 3) + summation(n - 2) + summation(n - 1);
        }

        return dp[n];

    }
}
