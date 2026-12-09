import java.util.Scanner;

public class Main {

    static int cnt;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            int start = sc.nextInt();
            int end = sc.nextInt();

            arr[i][0] = start;
            arr[i][1] = end;
        }

        cnt = 0;

        meeting_gap(arr);

        System.out.println(meeting(arr));
    }

    static int meeting(int[][] arr) {
        int n = arr.length;
        int last = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i][0] >= last) {
                cnt++;
                last = arr[i][1];
            }
        }

        return cnt;
    }

    static void meeting_gap(int[][] arr) {
        for (int gap = arr.length / 2; gap >= 1; gap /= 2) {
            meeting_sort(arr, gap);
        }
    }

    static void meeting_sort(int[][] arr, int gap) {
        int n = arr.length;

        for (int i = gap; i < n; i++) {
            int temp_0 = arr[i][0];
            int temp_1 = arr[i][1];
            int j = i - gap;
                for (; j >= 0; j -= gap) {
                    if (temp_1 < arr[j][1]) {
                        arr[j + gap][0] = arr[j][0];
                        arr[j + gap][1] = arr[j][1];
                    } else if (temp_1 == arr[j][1] && temp_0 < arr[j][0]) {
                        arr[j + gap][0] = arr[j][0];
                        arr[j + gap][1] = arr[j][1];
                    } else {
                        arr[j + gap][0] = temp_0;
                        arr[j + gap][1] = temp_1;
                        break;
                    }
                }
                arr[j + gap][0] = temp_0;
                arr[j + gap][1] = temp_1;
        }
    }

}
