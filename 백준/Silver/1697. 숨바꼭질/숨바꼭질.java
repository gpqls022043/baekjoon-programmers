import java.util.Scanner;
import java.util.Arrays;

public class Main {

    static int[] visited;
    static int[] queue;
    static int rear;
    static int front;
    static int k;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        k = sc.nextInt();
        visited = new int[100001];
        queue = new int[100001];
        Arrays.fill(visited, - 1);

        rear = 0;
        front = 0;
        visited[n]++;
        queue[rear++] = n;

        bfs();

        System.out.println(visited[k]);
    }

    static void bfs() {
        while (rear > front) {
            int temp = queue[front];

            if (temp * 2 <= 100000 && visited[temp * 2] == -1) {
                visited[temp * 2] = 1 + visited[temp];
                queue[rear++] = temp * 2;
                if (temp * 2 == k) break;
            }
            if (temp + 1 <= 100000 && visited[temp + 1] == -1) {
                visited[temp + 1] = 1 + visited[temp];
                queue[rear++] = temp + 1;
                if (temp + 1 == k) break;
            }
            if (temp - 1 >= 0 && visited[temp - 1] == -1) {
                visited[temp - 1] = 1 + visited[temp];
                queue[rear++] = temp - 1;
                if (temp - 1 == k) break;
            }

            front++;
        }
    }
}