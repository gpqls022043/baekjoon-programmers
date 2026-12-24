import java.util.*;

public class Main {

    static int[] dp;
    static int[] A;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] temp = new int[n];
        A = new int[n];
        dp = new int[n];
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            temp[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            A[i] = temp[n - i - 1];
        }

        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            long_sequence(i);
        }

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (max < dp[i]) max = dp[i];
        }

        System.out.println(max);
    }

    static int long_sequence(int n) {
        if (n == 0) {
            return dp[n];
        } else if (dp[n] != 0) {
            return dp[n];
        } else {

            int a = n;
            int max = Integer.MIN_VALUE;
            while (n >= 1) {
                if (A[a] < A[n - 1]) {
                    int temp = 1 + long_sequence(n - 1);

                    if (max < temp) {
                        max = temp;
                        dp[a] = temp;
                    }

                }
                n--;
            }

            n = a;

            if (dp[n] == 0) dp[n] = 1;

            return dp[n];
        }
    }
}