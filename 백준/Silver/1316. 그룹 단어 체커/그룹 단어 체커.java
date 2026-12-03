import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        String[] arr = new String[x];



        for (int i = 0; i < x; i++) {
            arr[i] = sc.next();
        }

        int cnt = 0;

        for (int i = 0; i < x; i++) {
            if (group_word_checker(arr[i]) == true) cnt++;
        }

        System.out.println(cnt);

    }

    static boolean group_word_checker(String str) {
        int n = str.length();
        int near = 0;

        for (int i = 0; i < n - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) near = 1;
            else near = 0;

            for (int j = i + 2; j < n; j++) {
                if (near == 0 && str.charAt(i) == str.charAt(j)) {
                    return false;
                } else if (str.charAt(i) != str.charAt(j)) near = 0;
            }

        }

        return true;
    }

}