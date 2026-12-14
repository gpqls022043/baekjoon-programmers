import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] card_num = new int[n];

        for (int i = 0; i < n; i++) {
            card_num[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        StringBuilder sb = new StringBuilder(0);

        gap_sort(card_num);

        for (int i = 0; i < m; i++) {
            int target = sc.nextInt();
            int l = left(card_num, target);

            if (l == -1) {
                sb.append(0).append(" ");
            } else {
                int r = right(card_num, target);
                sb.append(r - l + 1).append(" ");
            }
        }

        System.out.println(sb);
    }

    static int left(int[] arr, int target) {
        int start = 0, end = arr.length - 1, ans = -1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                ans = mid;          // 후보 저장
                end = mid - 1;      // 왼쪽으로만 계속
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static int right(int[] arr, int target) {
        int start = 0, end = arr.length - 1, ans = -1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                ans = mid;          // 후보 저장
                start = mid + 1;    // 오른쪽으로만 계속
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static void gap_sort(int[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap = gap / 2) {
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