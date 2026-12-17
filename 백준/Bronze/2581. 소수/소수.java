import java.util.Scanner;
import java.util.*;

public class Main {

    static int[] arr;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();
        arr = new int[n - 1];

        if (n == 1 && m == 1) {
            System.out.println(-1);
        } else if (n <= 2 && m <= 2) {
            System.out.println(2);
            System.out.println(2);
        }


        else {

            if (m == 1) m++;

            for (int i = 0; i < n - 1; i++) {
                arr[i] = i + 2;
            }

            int result = 0;
            int min = n;

            prime_num();

            for (int i = m - 2; i < n - 1; i++) {
                if (arr[i] != 0) {
                    result += arr[i];
                    if (min > arr[i]) {
                        min = arr[i];
                    }
                }
            }

            if (result == 0) {
                System.out.println(-1);
            } else {
                System.out.println(result);
                System.out.println(min);
            }
        }
    }

    static void prime_num()  {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                for (int j = i + arr[i]; j < n; j += arr[i]) {
                    arr[j] = 0;
                }
            }
        }
    }
}