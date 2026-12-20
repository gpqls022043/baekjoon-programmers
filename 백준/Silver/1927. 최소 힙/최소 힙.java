import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[(n * 2) + 2];
        int index = 0;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (index == 0 && x == 0) System.out.println(0);

            else if (x == 0) {
                System.out.println(arr[1]);

                arr[1] = arr[index];
                arr[index] = 0;
                index--;

                int temp_index = 1;

                while ((arr[temp_index * 2] != 0 && arr[(temp_index * 2) + 1] != 0) && (arr[temp_index * 2] < arr[temp_index] || arr[(temp_index * 2) + 1] < arr[temp_index])) {
                    if (arr[temp_index * 2] < arr[(temp_index * 2) + 1]) {
                        int temp = arr[temp_index];
                        arr[temp_index] = arr[temp_index * 2];
                        arr[temp_index * 2] = temp;
                        temp_index = temp_index * 2;

                    } else {
                        int temp = arr[temp_index];
                        arr[temp_index] = arr[(temp_index * 2) + 1];
                        arr[(temp_index * 2) + 1] = temp;
                        temp_index = (temp_index * 2) + 1;
                    }
                }

                if (arr[temp_index * 2] == 0 && arr[(temp_index * 2) + 1] == 0) {
                    continue;
                } else if (arr[temp_index * 2] == 0 && arr[(temp_index * 2) + 1] < arr[temp_index]) {
                    int temp = arr[temp_index];
                    arr[temp_index] = arr[(temp_index * 2) + 1];
                    arr[(temp_index * 2) + 1] = temp;
                    temp_index = (temp_index * 2) + 1;
                } else if (arr[(temp_index * 2) + 1] == 0 && arr[temp_index * 2] < arr[temp_index]) {
                    int temp = arr[temp_index];
                    arr[temp_index] = arr[temp_index * 2];
                    arr[temp_index * 2] = temp;
                    temp_index = temp_index * 2;
                }

            } else {
                index++;
                arr[index] = x;
                int temp_index = index;
                while (arr[temp_index / 2] > arr[temp_index] && temp_index != 0 && arr[temp_index / 2] != 0) {
                    int temp = arr[temp_index / 2];
                    arr[temp_index / 2] = arr[temp_index];
                    arr[temp_index] = temp;
                    temp_index /= 2;
                }
            }
        }
    }
}