import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(stair_down(arr));

    }

    static int stair_down(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];

        if (n == 1) {
            return arr[0];
        }
        
        if (n == 2) {
            dp[0] = arr[0];
            dp[1] = arr[0] + arr[1];
            return dp[n - 1];
        }
        dp[0] = arr[0];
        dp[1] = arr[0] + arr[1];
        dp[2] = arr[0] + arr[2] > arr[1] + arr[2] ? arr[0] + arr[2] : arr[1] + arr[2];

        for (int i = 3; i < n; i++) {
            int a = dp[i - 2] + arr[i];
            int b = dp[i - 3] + arr[i - 1] + arr[i];

            if (a > b) dp[i] = a;
            else dp[i] = b;

        }

        return dp[n - 1];
    }
}