import java.util.Scanner;
import java.util.*;

public class Main {

    static int n;
    static int m;
    static int[] result;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        result = new int[m];

        sequence(1, 0);
    }

    static void sequence(int start, int depth) {
        if (depth == m) {
            for (int i = 0; i < m; i++) {
                System.out.print(result[i] + " ");
            }
            System.out.println();
        }

        else {
            for (int i = start; i <= n; i++) {
                result[depth] = i;
                sequence(i, depth + 1);
            }
        }
    }
}