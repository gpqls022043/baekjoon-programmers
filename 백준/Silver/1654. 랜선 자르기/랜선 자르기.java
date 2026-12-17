import java.util.Scanner;
import java.util.*;

public class Main {

    static int k;
    static int n;
    static int[] lanCable;
    static long value;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        k = sc.nextInt();
        n = sc.nextInt();
        long sum = 0;
        lanCable = new int[k];

        for (int i = 0; i < k; i++) {
            lanCable[i] = sc.nextInt();
            sum += lanCable[i];
        }


        int result = 0;
        long leng = sum / k;

        binary_search(1, sum);

        System.out.println(value);
    }

    static long binary_search(long start, long end) {

        long mid = (start + end) / 2;

        while (start <= end) {
            int result = 0;

            for (int i = 0; i < k; i++) {
                result += lanCable[i] / mid;
            }

            if (result < n) {
                return binary_search(start, mid - 1);
            } else if (result >= n) {
                value = mid;
                return binary_search(mid + 1, end);
            }
        }

        return mid;
    }
}