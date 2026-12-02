import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int[] stick = new int[64];
        stick[0] = 64;
        int i = 0;

        while (true) {

            int result = 0;

            for (int j = 0; j < stick.length; j++) {
                if (stick[j] == 0) break;
                result += stick[j];
            }

            if (result == x) break;

            else if (result > x) {
                int half = stick[i] / 2;

                if (result - half >= x) {
                    stick[i] = half;
                } else {
                    stick[i] = half;
                    stick[i + 1] = half;
                    i++;
                }
            }
        }

        System.out.println(i + 1);
    }
}