import java.util.Scanner;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] copy = Arrays.stream(arr).distinct().toArray();

        gap_sort(copy);

        for (int i = 0; i < n; i++) {
            sb.append(binary_search(arr[i], copy, 0, copy.length - 1));
            sb.append(" ");
        }

        System.out.println(sb);
    }

    static int binary_search(int target, int[] copy, int start, int end) {
        int mid = (start + end) / 2;

        while (start <= end) {
            if (target > copy[mid]) {
                return binary_search(target, copy, mid + 1, end);
            } else if (target < copy[mid]) {
                return binary_search(target, copy, start, mid - 1);
            } else {
                return mid;
            }
        }

        return mid;
    }

    static void gap_sort(int[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            sort(arr, gap);
        }
    }

    static void sort(int[] arr, int gap) {
        int n = arr.length;

        for (int i = gap; i < n; i++) {
            int temp = arr[i];
            int j = i - gap;

            for (; j >= 0; j -= gap) {
                if (temp < arr[j]) {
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