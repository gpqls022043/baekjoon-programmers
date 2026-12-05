import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        gap_sort(arr);

        int result = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j >= 0; j--) {
                result += arr[j];
            }
        }

        System.out.println(result);
    }

    static void gap_sort(int[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            sort(arr, gap);
        }
    }

    static void sort(int[] arr, int gap) {
        int n = arr.length;
        int temp;

        for (int i = gap; i < n; i++) {
            temp = arr[i];
            int j = i - gap;

            for (; j >= 0; j -= gap) {
                if (arr[j] > temp) {
                    arr[j + gap] = arr[j];
                } else
                    break;

            }
            arr[j + gap] = temp;
        }
    }
}