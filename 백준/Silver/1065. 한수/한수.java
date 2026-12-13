import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 99) System.out.println(n);
        else System.out.println(hansu(n));
    }

    static int hansu(int n) {
        int result = 99;

        for (int i = 100; i <= n; i++) {

            String str = String.valueOf(i);
            int[] arr = new int[str.length()];

            for (int j = 0; j < arr.length; j++) {
                arr[j] = str.charAt(j) - '0';
            }

            int difference = arr[0] - arr[1];
            int cnt = 1;
            for (int j = arr.length - 1; j > 0; j--) {
                if (difference == arr[j - 1] - arr[j]) cnt++;
            }

            if (cnt == arr.length) result++;
        }

        return result;
    }
}
