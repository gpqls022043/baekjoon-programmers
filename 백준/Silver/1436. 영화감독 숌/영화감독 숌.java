import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(counter(n));
    }

    static int counter (int n) {
        int destination = 666;
        int cnt = 0;

        for (int i = destination; i <= 10000000; i++) {
            if (cnt == n) return i - 1;

            if (have_destination(i)) cnt++;
        }

        return 0;
    }

    static boolean have_destination(int n) {
        String str = n + "";

        for (int i = 0; i < str.length() - 2; i++) {
            if (str.charAt(i) == str.charAt(i + 1) && str.charAt(i + 1) == str.charAt(i + 2) && str.charAt(i) == '6') return true;
        }

        return false;
    }
}