import java.util.*;

public class Main {

    static int[] queue;
    static int rear;
    static int front;
    static int n;
    static int m;
    static int queueLength;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        for (int i = 0; i < x; i++) {
            n = sc.nextInt();
            m = sc.nextInt();
            m++;
            queue = new int[n + 1];
            rear = 0;
            front = 0;
            int result = 0;
            queueLength = n;

            for (int j = 0; j < n; j++) {
                queue[++rear] = sc.nextInt();
            }

            if (n != 1) {
                for (int j = 0; j < n; j++) {
                    max_value();
                    if (m == (front + 1) % (n + 1)) {
                        result++;
                        System.out.println(result);
                        break;
                    } else {
                        front = (front + 1) % (n + 1);
                        result++;
                        queueLength--;

                    }
                }
            } else {
                System.out.println(1);
            }
        }
    }

    static void max_value() {
        boolean tf = true;

        while (tf) {
            front = (front + 1) % (n + 1);
            int max = queue[front];

            if (queueLength == 1) break;

            for (int i = 1; i < queueLength; i++) {
                if (max < queue[(front + i) % (n + 1)]) {
                    if (front == m) {
                        m = (front + queueLength) % (n + 1);
                    }
                    queue[(front + queueLength) % (n + 1)] = queue[front];
                    rear = (rear + 1) % (n + 1);
                    tf = true;

                    break;
                } else {
                    tf = false;
                }
            }
        }

        front = (front + n) % (n + 1);
    }
}