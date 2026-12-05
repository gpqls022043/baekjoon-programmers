import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr1 = new int[n];

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] arr2 = new int[m];

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        gap_sort(arr1);

        int[] result = new int[arr2.length];
        result = find_number(arr2, arr1);

        for(int i = 0; i < m; i++) {
            System.out.println(result[i]);
        }
    }


    static int[] find_number(int[] m_arr, int[] a_arr) {
        int m = m_arr.length;
        int a = a_arr.length;

        int[] result = new int[m_arr.length];

        for (int i = 0; i < m; i++) {
            if (binary_search(a_arr, m_arr[i], 0, a / 2, a - 1)) result[i] += 1;
        }

        return result;
    }

    static void gap_sort(int[] arr) {
        for (int gap = arr.length / 2; gap >= 1; gap /= 2) {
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
                    break;
                }
            }

            arr[j + gap] = temp;

        }
    }

    static boolean binary_search(int[] arr, int target, int start, int mid, int end) {
        if (end - start <= 1) {
            if (arr[start] == target || arr[end] == target) return true;
            else return false;
        }
        if (arr[mid] == target) return true;
        else if (arr[mid] > target) {

            end = mid - 1;
            mid = mid - (end - start) / 2;

            return binary_search(arr, target, start, mid, end);
        } else if (arr[mid] < target) {

            start = mid + 1;
            mid = mid + (end - start) / 2;

            return binary_search(arr, target, start, mid, end);
        } else return false;
    }
}