import java.util.Scanner;
import java.lang.Math;
import java.util.*;

public class Main {

    static int[][] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] triangle = new int[n][n];
        int index = 0;
        dp = new int[n][n];   //0에는 최대값, 1에는 row, 2에는 column

        for (int i = 0; i < n; i++) {
            for(int j = 0; j <= i; j++) {
                triangle[i][j] = sc.nextInt();
            }
        }

        dp[0][0] = triangle[0][0];

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0) {
                    dp[i][j] = triangle[i][j] + dp[i - 1][j];
                } else if (dp[i - 1][j] > dp[i - 1][j - 1]) {
                    dp[i][j] = triangle[i][j] + dp[i - 1][j];
                } else {
                    dp[i][j] = triangle[i][j] + dp[i - 1][j - 1];
                }
            }
        }

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (max< dp[n - 1][i]) max = dp[n - 1][i];
        }

        System.out.println(max);
    }

}