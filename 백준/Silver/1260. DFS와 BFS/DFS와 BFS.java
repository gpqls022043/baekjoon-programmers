import java.util.Scanner;

public class Main {

    static int n;
    static int[][] graph;
    static boolean[] visited;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        int m = sc.nextInt();
        int v = sc.nextInt();

        graph = new int[n + 1][n + 1];
        visited = new boolean[n + 1];

        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            graph[a][b] = 1;
            graph[b][a] = 1;
        }

        dfs(v);
        System.out.println();

        visited = new boolean[n + 1];

        bfs(v);
    }

    static void dfs(int cur) {
        visited[cur] = true;
        System.out.print(cur + " ");

        for (int i = 1; i <= n; i++) {
            if (graph[cur][i] == 1 && visited[i] == false) {
                dfs(i);
            }
        }
    }

    static void bfs(int start) {

        int[] queue = new int[n + 1];
        int front = 1;
        int rear = 1;

        queue[rear++] = start;
        visited[start] = true;

        while (front < rear) {
            int cur = queue[front++];
            System.out.print(cur + " ");

            for (int i = 1; i <= n; i++) {
                if (graph[cur][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue[rear++] = i;
                }
            }


        }
    }
}