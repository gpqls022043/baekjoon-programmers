import java.util.Scanner;

public class Main {

    static int[][] dist;
    static int[][] queue;
    static int rear;
    static int front;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] maze = new int[n + 2][m + 2];
        dist = new int[n + 2][m + 2];
        queue = new int[n * m][2];

        for (int i = 1; i <= n; i++) {
            String line = sc.next();

            for (int j = 1; j <= m; j++) {
                maze[i][j] = line.charAt(j - 1) - '0';
            }
        }

        dist[1][1] = 1;
        queue[0][0] = 1;
        queue[0][1] = 1;
        rear = 1;
        front = 0;

        bfs(maze);

        System.out.println(dist[n][m]);
    }

    static void bfs(int[][] arr) {
        int[] dr = {-1, 0, 0, 1};
        int[] dc = {0, -1, 1, 0};

        while (rear > front) {
            int index_0 = queue[front][0];
            int index_1 = queue[front][1];

            for (int i = 0; i < 4; i++) {
                if (arr[index_0 + dr[i]][index_1 + dc[i]] == 1 && dist[index_0 + dr[i]][index_1 + dc[i]] == 0) {
                    dist[index_0 + dr[i]][index_1 + dc[i]] = dist[index_0][index_1] + 1;
                    queue[rear][0] = index_0 + dr[i];
                    queue[rear][1] = index_1 + dc[i];
                    rear++;
                }
            }

            front++;
        }
    }

}
