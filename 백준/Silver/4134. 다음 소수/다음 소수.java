import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        long[] arr;

        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();

            while (!isPrime(n)) {
                n++;
            }

            System.out.println(n);
        }
    }

    static boolean isPrime(long n) {
        if (n < 2) return false;

        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
