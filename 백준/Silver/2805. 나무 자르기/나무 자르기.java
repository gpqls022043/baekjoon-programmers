import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] tree_arr = new int[n];

        for (int i = 0; i < n; i++) {
            tree_arr[i] = sc.nextInt();
        }

        gap_sort(tree_arr);

        int start = tree_arr[0];
        int result = 0;

        while (result < m) {
            for (int i = start - 1; i >= 0; i--) { //자를 놓이
                result = 0;
                for (int j = 0; j < n; j++) {
                    int a = tree_arr[j];

                    if (a > i) {
                        result += a - i;
                    } else break;
                }

                if (result >= m) {
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    static void gap_sort(int[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            sort(arr, gap);
        }
    }

    static void sort(int[] arr, int gap) {
        int n = arr.length;

        for(int i = gap; i < n; i++) {
            int temp = arr[i];
            int j = i - gap;

            for (; j >= 0; j -= gap) {
                if (temp > arr[j]) {
                    arr[j + gap] = arr[j];
                } else {
                    arr[j + gap] = temp;
                    break;
                }
            }
            arr[j + gap] = temp;
        }
    }
}