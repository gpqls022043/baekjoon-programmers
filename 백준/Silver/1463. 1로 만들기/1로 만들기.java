import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(make_one(n));
    }

    static int make_one(int n) {
        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 0;
        for (int i = 2; i <= n; i++) {
            if (i % 3 == 0 && i % 2 == 0) {
                if (dp[i / 3] <= dp[i / 2] && dp[i / 3] <= dp[i - 1]) {
                    dp[i] = 1 + dp[i / 3];
                } else if (dp[i / 2] <= dp[i / 3] && dp[i / 2] <= dp[i - 1]) {
                    dp[i] = 1 + dp[i / 2];
                } else {
                    dp[i] = 1 + dp[i - 1];
                }
            } else if (i % 3 == 0) {
                if (dp[i / 3] <= dp[i - 1]) {
                    dp[i] = 1 + dp[i / 3];
                } else {
                    dp[i] = 1 + dp[i - 1];
                }
            } else if (i % 2 == 0) {
                if (dp[i / 2] <= dp[i - 1]) {
                    dp[i] = 1 + dp[i / 2];
                } else {
                    dp[i] = 1 + dp[i - 1];
                }
            } else {
                dp[i] = 1 + dp[i - 1];
            }
            
        }

        return dp[n];
    }
}