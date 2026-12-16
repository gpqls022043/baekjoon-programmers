import java.util.Scanner;
import java.util.Arrays;

public class Main {

    static boolean[] visited;
    static int[] queue;
    static int rear;
    static int front;
    static int m;
    static int n;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        int[][] graph = new int[n + 2][n + 2];
        visited = new boolean[n + 2];

        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            graph[a][b] = 1;
            graph[b][a] = 1;
        }

        int result = 0;

        for (int i = 1; i <= n; i++) {

            queue = new int[n + 2];
            rear = 0;
            front = 0;

            if (visited[i] == false) {
                queue[rear++] = i;
                visited[i] = true;
                bfs(graph);
                result++;
            }
        }

        System.out.println(result);

    }

    static void bfs(int[][] graph) {
        while (rear > front) {
            int temp = queue[front];

            for (int i = 1; i <= n; i++) {
                if (graph[temp][i] == 1 && visited[i] == false) {
                    queue[rear++] = i;
                    visited[i] = true;
                }
            }

            front++;
        }
    }
}