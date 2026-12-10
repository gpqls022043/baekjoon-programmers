import java.util.Scanner;

public class Main {

    static char push_pop;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int pre_num = n;
        int new_num = 0;
        int cnt = 0;

        while (new_num != n) {
            new_num = (pre_num / 10) + (pre_num % 10);

            new_num = (new_num % 10) + ((pre_num % 10) * 10);
            pre_num = new_num;
            cnt++;
        }

        if (n == 0) System.out.println(1);
        else System.out.println(cnt);
    }

}
