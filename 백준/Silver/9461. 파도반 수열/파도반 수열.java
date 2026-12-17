import java.util.Scanner;
import java.util.*;

public class Main {

    static long[] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            dp = new long[n + 8];
            dp[0] = 0;
            dp[1] = 1;
            dp[2] = 1;
            dp[3] = 1;
            dp[4] = 2;
            dp[5] = 2;
            dp[6] = 3;
            dp[7] = 4;
            dp[8] = 5;
            System.out.println(triangle(n));
        }
    }

    static long triangle(int n) {
        if (n <= 8) {
            return dp[n];
        } else if (dp[n] != 0) {
            return dp[n];
        } else {
            return dp[n] = triangle(n - 1) + triangle(n - 5);
        }
    }
}