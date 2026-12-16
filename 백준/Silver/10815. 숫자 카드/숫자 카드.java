import java.util.Scanner;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Set<Integer> card_set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            card_set.add(sc.nextInt());
        }

        int m = sc.nextInt();
        int[] arr = new int[m];
        int[] result = new int[m];

        for (int i = 0; i < m; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            if (card_set.contains(arr[i]) == true) {
                result[i] = 1;
            }

            System.out.print(result[i] + " ");
        }


    }
}