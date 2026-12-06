import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr;

        if (n == 1) {
            arr = new int[m - 1];
            for (int i = 0; i < m - 1; i++) {
                arr[i] = i + 2;
            }
        } else {
            arr = new int[m - 1];
            for (int i = 0; i < m - 1; i++) {
                arr[i] = i + 2;
            }
        }

        prime_number(arr);

        for (int i = 0; i < m - 1; i++) {
            if (arr[i] != 0 && arr[i] >= n) System.out.println(arr[i]);
        }
    }

    static void prime_number(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) continue;

            for (int j = i + arr[i]; j < n; j += arr[i]) {

                if (arr[j] % arr[i] == 0) {
                    arr[j] = 0;
                }
            }
        }
    }
}