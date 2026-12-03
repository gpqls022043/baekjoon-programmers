import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int[] arr = new int[x];

        for (int i = 0; i < x; i++) {
            arr[i] = sc.nextInt();
        }

        shell_sort(arr);

        for (int i = 0; i < x; i++) {
            System.out.println(arr[i]);
        }

    }

    static void shell_sort(int[] arr) {

        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            shell_selection_sort(arr, gap);
        }
    }

    static void shell_selection_sort(int[] arr, int gap) {

        int n = arr.length;

        for (int i = gap; i < n; i++) {
            int temp = arr[i];
            int j = i - gap;
            for (; j >= 0; j -= gap) {
                if (arr[j] > temp) arr[j + gap] = arr[j];
                else break;
            }

            arr[j + gap] = temp;
        }
    }

}