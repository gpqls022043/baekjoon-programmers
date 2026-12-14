import java.util.Scanner;

public class Main {

    static long[] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new long[n + 2];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;

        System.out.println(tiling(n));
    }

    static long tiling(int n) {
        if (n <= 2) {
            return dp[n];
        }

        if (dp[n] != 0) {
            return dp[n];
        } else {
            dp[n] = tiling(n - 1) + tiling(n - 2);
            if (dp[n] >= 10007) {
                dp[n] = dp[n] % 10007;
            }
            return dp[n];
        }
    }
}