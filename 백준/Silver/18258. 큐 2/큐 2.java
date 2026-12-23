import java.util.*;

public class Main {

    static int[] queue;
    static int front;
    static int rear;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int n = sc.nextInt();

        queue = new int[n];
        front = -1;
        rear = -1;

        for (int i = 0; i < n; i++) {
            String str = sc.next();

            if (str.equals("push")) {
                int num = sc.nextInt();
                queue[++rear] = num;
            } else if (str.equals("pop"))  {
                if (rear != front) {
                    sb.append(queue[++front]);
                    sb.append("\n");
                } else {
                    sb.append(-1);
                    sb.append("\n");
                }
            } else if (str.equals("size")) {
                sb.append(rear - front);
                sb.append("\n");
            } else if (str.equals("empty"))  {
                if (rear == front)  {
                    sb.append(1);
                    sb.append("\n");
                } else {
                    sb.append(0);
                    sb.append("\n");
                }
            } else if (str.equals("front"))  {
                if (rear != front) {
                    sb.append(queue[front + 1]);
                    sb.append("\n");
                } else {
                    sb.append(-1);
                    sb.append("\n");
                }
            } else if (str.equals("back")) {
                if (rear != front) {
                    sb.append(queue[rear]);
                    sb.append("\n");
                } else {
                    sb.append(-1);
                    sb.append("\n");
                }
            }
        }

        System.out.println(sb);
    }
}