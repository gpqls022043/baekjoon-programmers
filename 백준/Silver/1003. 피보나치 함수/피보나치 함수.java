import java.util.Scanner;

public class Main {

    static int[][] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();

            dp = new int[n + 1][3];
            int f = fibonacci(n);
            System.out.println(dp[n][1] + " " + dp[n][2]);

        }


    }

    static int fibonacci(int n) {

        if (n == 0) {
            dp[0][1] = 1;
            dp[0][2] = 0;
            return dp[0][0] = 0;
        } else if (n == 1) {
            dp[1][1] = 0;
            dp[1][2] = 1;
            return dp[1][0] = 1;
        }

        if (dp[n][0] != 0) {
            return dp[n][0];
        } else {
            dp[n][0] = fibonacci(n - 1) + fibonacci(n - 2);
            dp[n][1] = dp[n - 1][1] + dp[n - 2][1];
            dp[n][2] = dp[n - 1][2] + dp[n - 2][2];
            return dp[n][0];
        }
    }
}
