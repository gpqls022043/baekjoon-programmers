import java.util.Scanner;

public class Main {

    static int[] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        String[] parts_minus = str.split("-");
        dp = new int[parts_minus.length];

        if (parts_minus.length == 1) {
            String[] parts_plus = str.split("\\+");
            int result = 0;

            for (int i = 0; i < parts_plus.length; i++) {
                result += Integer.parseInt(parts_plus[i]);
            }

            System.out.println(result);
        } else {
            int index = 0;

            for (int i = 0; i < parts_minus.length; i++) {
                int result = 0;
                String[] parts_plus = parts_minus[i].split("\\+");

                for (int j = 0; j < parts_plus.length; j++) {
                    result += Integer.parseInt(parts_plus[j]);
                }

                dp[index] = result;
                index++;
            }

            int result = dp[0];
            for (int i = 1; i < parts_minus.length; i++) {
                result -= dp[i];
            }

            System.out.println(result);
        }


    }
}