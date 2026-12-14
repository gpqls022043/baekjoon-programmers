import java.util.Scanner;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        String[] arr = new String[n > m ? n : m];

        HashSet<String> listen_set = new HashSet<>();
        HashSet<String> see_set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            listen_set.add(sc.next());
        }

        for (int i = 0; i < m; i++) {
            see_set.add(sc.next());
        }

        int cnt = 0;

        if (n > m) {
            listen_set.retainAll(see_set);
            int i = 0;

            while (true) {
                for (String x : listen_set) {
                    arr[i] = x;
                    i++;
                    cnt = i;
                }
                break;
            }
        } else {
            see_set.retainAll(listen_set);
            int i = 0;

            while (true) {
                for (String x : see_set) {
                    arr[i] = x;
                    i++;
                    cnt = i;
                }
                break;
            }
        }

        gap_sort(arr);

        System.out.println(cnt);
        for (int i = 0; i < cnt; i++) {
            if (arr[i] == null) break;
            System.out.println(arr[i]);
        }


    }

    static void gap_sort(String[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            sort(arr, gap);
        }
    }

    static void sort(String[] arr, int gap) {
        int n = arr.length;

        for (int i = gap; i < n; i++) {

            String temp = arr[i];
            int j = i - gap;

            if (temp == null) break;

            for (; j >= 0; j -= gap) {
                if (temp.compareTo(arr[j]) < 0) {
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