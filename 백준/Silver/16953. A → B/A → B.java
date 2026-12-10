import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int cnt = 0;

        while (b > a) {
            String str_b = String.valueOf(b);

            if (str_b.charAt(str_b.length() - 1) == '1') {
                str_b = str_b.substring(0, str_b.length() - 1) + str_b.substring(str_b.length());
                b = Integer.parseInt(str_b);
            } else if (b % 2 == 0){
                b = b / 2;
            } else {
                break;
            }

            cnt++;
        }

        if (b == a) {
            System.out.println(cnt + 1);
        } else {
            System.out.println(-1);
        }
    }
}
