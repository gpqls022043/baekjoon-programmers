import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        word_gap_sort(arr);

        System.out.println(arr[0]);
        for (int i = 1; i < n; i++) {
            if (!arr[i - 1].equals(arr[i])) {
                System.out.println(arr[i]);
            }
        }
    }

    static void word_gap_sort(String[] arr) {
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            word_sort(arr, gap);
        }
    }


    static void word_sort(String[] arr, int gap) {
        int n = arr.length;

        for (int i = gap; i < n; i++) {  //temp의 인덱스 (움직일 값의 위치)

            String temp = arr[i]; //움직일 값
            int j = i - gap;

            for (; j >= 0; j -= gap) { //temp gap앞의 값을 비교하기 위한 인덱스들

                if (isBigger(arr[j], temp)) arr[j + gap] = arr[j];  //앞의 값이나 사전순으로 더 클 경우.
                else {
                    break;
                }
            }
            arr[j + gap] = temp;
        }
    }

    static boolean isBigger(String str1, String str2) {
        if (str1.length() != str2.length()) return str1.length() > str2.length();
        return str1.compareTo(str2) > 0; //str1이 더 클때 true, str1이 작거나 같을때 false
    }
}