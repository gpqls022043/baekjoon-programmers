import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int[] arr = new int[]{1, 1};

        find_fraction(arr, x);

        System.out.println(arr[0] + "/" + arr[1]);
    }

    static void find_fraction(int[] arr, int n) {
        int cnt = 0;
        int a = 1;
        int b = 0;
        int temp;

        for (int i = 2; i < 1000000; i++) {   //분자와 분모의 합.
            for (int j = 1; j <= i - 1; j++) {

                arr[a] = j;
                arr[b] = i - j;
                cnt++;

                if (cnt == n) return;
            }
            temp = a;
            a = b;
            b = temp;
        }
    }
}