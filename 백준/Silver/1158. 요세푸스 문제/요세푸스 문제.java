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
        queue = new int[n + 1];
        rear = 0;
        front = 0;

        for (int i = 0; i < n; i++) {
            queue[++rear] = i + 1;
        }

        while (rear != front) {

            for (int i = 0; i < k - 1; i++) {
                rear = (rear + 1) % (n + 1);
                front = (front + 1) % (n + 1);

                queue[rear] = queue[front];
            }

            front = (front + 1) % (n + 1);

            sb.append(queue[front]);
            sb.append(", ");

        }

        sb.setLength(sb.length() - 2);
        sb.append(">");
        System.out.println(sb);
    }

}