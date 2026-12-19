import java.util.Scanner;
import java.lang.Math;
import java.util.*;

public class Main {

    static int[] queue;
    static int rear;
    static int front;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        sb.append("<");

        int n = sc.nextInt();
        int k = sc.nextInt();
        int cnt = 0;
        queue = new int[n];
        rear = -1;
        front = -1;

        for (int i = 0; i < n; i++) {
            queue[i] = i + 1;
        }

        while (cnt != n) {

            for (int i = 0; i < k; i++) {
                front = (front + 1) % n;

                while (queue[front] == 0) {
                    front = (front + 1) % n;
                }
            }

            sb.append(queue[front]);
            sb.append(", ");
            queue[front] = 0;
            cnt++;

        }

        sb.setLength(sb.length() - 2);
        sb.append(">");
        System.out.println(sb);
    }

}