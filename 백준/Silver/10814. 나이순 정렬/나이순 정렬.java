import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[][] arr = new String[n][2];
        temp = new String[n][2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.next();
            }
        }

        merge_sort(arr, 0, n - 1);

        for(int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static String[][] temp;

    static void merge_sort(String[][] arr, int left, int right) {

        if (left < right) {
            int mid = (left+right) / 2;
            merge_sort(arr, left, mid);
            merge_sort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(String[][] arr, int left, int mid, int right) {
        int s_1 = left;
        int e_1 = mid;
        int s_2 = mid + 1;
        int e_2 = right;
        int index = left;

        while(s_1 <= e_1 && s_2 <= e_2) {
            if (Integer.parseInt(arr[s_1][0]) <= Integer.parseInt(arr[s_2][0])) {
                temp[index] = arr[s_1];
                s_1++;
                index++;
            } else {
                temp[index] = arr[s_2];
                s_2++;
                index++;
            }
        }

        while(s_1 <= e_1) {
            temp[index] = arr[s_1];
            index++;
            s_1++;
        }

        while(s_2 <= e_2) {
            temp[index] = arr[s_2];
            index++;
            s_2++;
        }

        for (int i = left; i <= right; i++) {
            arr[i] = temp[i];
        }
    }

}