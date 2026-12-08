import java.util.Scanner;

public class Main {

    static boolean[] visited;
    static int[][] graph;
    static int[] queue;
    static int rear = 0;
    static int front = -1;
    static int cnt;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertex = sc.nextInt();
        int edge = sc.nextInt();

        graph = new int[vertex + 1][vertex + 1];

        for (int i = 1; i <= edge; i++) {
            int a = sc.nextInt(); int b = sc.nextInt();

            graph[a][b] = 1;
            graph[b][a] = 1;
        }

        queue = new int[vertex + 1];
        visited = new boolean[vertex + 1];
        queue[0] = 1;
        visited[1] = true;
        cnt = -1;

        bfs(1);

        System.out.println(cnt);
    }

    static void bfs(int index) {
        if (rear > front) {
            int n = graph.length;

            for (int i = 1; i < n; i++) {
                if (visited[i] == false && index != i && graph[index][i] == 1) {
                    visited[i] = true;
                    queue[++rear] = i;
                }
            }

            queue[++front] = 0;
            cnt++;
            bfs(queue[front + 1]);
        }
    }
}
