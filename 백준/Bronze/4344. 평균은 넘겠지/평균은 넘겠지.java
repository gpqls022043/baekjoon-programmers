import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int c = sc.nextInt();
        int[] grade;

        for (int i = 0; i < c; i++) {
            int n = sc.nextInt();
            grade = new int[n];
            for (int j = 0; j < n; j++) {
                grade[j] = sc.nextInt();
            }

            double avg = average(grade);
            System.out.printf("%.3f%%\n", ratio(grade, avg) * 100);
        }


    }

    static double ratio(int[] arr, double avg) {
        double n = arr.length;
        double num = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > avg) num++;
        }


        return (num / n);
    }

    static double average(int[] arr) {
        int n = arr.length;
        double result = 0;

        for(int i = 0; i < n; i++) {
            result += arr[i];
        }

        return result / n;
    }
}
