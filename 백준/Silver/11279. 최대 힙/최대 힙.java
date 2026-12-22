import java.util.*;

public class Main {

    static int[] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int index = 1;

        arr = new int[2 * n];

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (x == 0 && arr[1] == 0) {
                System.out.println(0);
            } else if (x == 0) {
                System.out.println(arr[1]);
                arr[1] = arr[--index];
                arr[index] = 0;
                max();
            } else {
                arr[index] = x;
                change_max(index);
                index++;
            }
        }
    }

    static void max() {
        int index = 1;

        while (arr[index * 2] != 0) {
            if (arr[index * 2] >= arr[index] || arr[(index * 2) + 1] >= arr[index]) {
                if (arr[index * 2] > arr[(index * 2) + 1]) {
                    int temp = arr[index];
                    arr[index] = arr[index * 2];
                    arr[index * 2] = temp;
                    index = index * 2;
                } else {
                    int temp = arr[index];
                    arr[index] = arr[(index * 2) + 1];
                    arr[(index * 2) + 1] = temp;
                    index = (index * 2) + 1;
                }
            }
            else {
                break;
            }
        }
    }

    static void change_max(int index) {
        boolean tf = true;

        while (tf) {
            if (index > 1) {
                if (arr[index / 2] < arr[index]) {
                    int temp = arr[index];
                    arr[index] = arr[index / 2];
                    arr[index / 2] = temp;
                    index = index / 2;
                    tf = true;
                } else {
                    tf = false;
                }

            } else {
                tf = false;
            }
        }
    }
}