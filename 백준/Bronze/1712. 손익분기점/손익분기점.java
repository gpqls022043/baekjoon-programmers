import java.util.Scanner;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (c <= b) {
            System.out.println(-1);
        } else {
            long totalIncome = 0;
            long totalCost = a;
            int cnt = 0;

            while (totalIncome <= totalCost) {
                totalIncome += c;
                totalCost += b;
                cnt++;
            }

            System.out.println(cnt);
        }
    }
}