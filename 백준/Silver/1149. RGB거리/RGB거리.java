import java.util.Scanner;
import java.util.*;

public class Main {

    static int[][] dp;
    static int[][] cost;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        cost = new int[n][3];
        dp = new int[n][3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                cost[i][j] = sc.nextInt();
            }
        }

        dp[0][0] = cost[0][0];
        dp[0][1] = cost[0][1];
        dp[0][2] = cost[0][2];

        paint_cost(n - 1);

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < 3; i++) {
            if (min > dp[n - 1][i]) min = dp[n - 1][i];
        }

        System.out.println(min);
    }

    static int[] paint_cost(int n) {
        if (n <= 0) {
            return dp[n];
        } else {
            if (dp[n][0] != 0) {
                return dp[n];
            } else {
                dp[n][0] = cost[n][0] + paint_cost(n - 1)[1] < cost[n][0] + paint_cost(n - 1)[2] ? cost[n][0] + paint_cost(n - 1)[1] : cost[n][0] + paint_cost(n - 1)[2];
                dp[n][1] = cost[n][1] + paint_cost(n - 1)[0] < cost[n][1] + paint_cost(n - 1)[2] ? cost[n][1] + paint_cost(n - 1)[0] : cost[n][1] + paint_cost(n - 1)[2];
                dp[n][2] = cost[n][2] + paint_cost(n - 1)[0] < cost[n][2] + paint_cost(n - 1)[1] ? cost[n][2] + paint_cost(n - 1)[0] : cost[n][2] + paint_cost(n - 1)[1];
                return dp[n];
            }
        }
    }

}