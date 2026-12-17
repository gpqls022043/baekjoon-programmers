import java.util.Scanner;
import java.util.*;

public class Main {

    static boolean[][] visited;
    static int[][] queue;
    static int rear;
    static int front;
    static int n;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        char[][] picture = new char[n + 2][n + 2];

        for (int i = 1; i <= n; i++) {
            String line = sc.next();

            for (int j = 0; j < n; j++) {
                picture[i][j + 1] = line.charAt(j);
            }
        }

        visited = new boolean[n + 2][n + 2];
        int result = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (visited[i][j] == false) {

                    queue = new int[n * n][2];
                    rear = 0;
                    front = 0;
                    queue[rear][0] = i;
                    queue[rear][1] = j;
                    rear++;
                    visited[i][j] = true;
                    normal_bfs(picture);
                    result++;
                }
            }
        }

        System.out.print(result + " ");

        visited = new boolean[n + 2][n + 2];
        result = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (visited[i][j] == false) {

                    queue = new int[n * n][2];
                    rear = 0;
                    front = 0;
                    queue[rear][0] = i;
                    queue[rear][1] = j;
                    rear++;
                    visited[i][j] = true;
                    blind_bfs(picture);
                    result++;
                }
            }
        }

        System.out.println(result);
    }

    static void blind_bfs(char[][] arr) {
        int[] dr = {-1, 0, 0, 1};
        int[] dc = {0, -1, 1, 0};

        while (rear > front) {
            int temp_0 = queue[front][0];
            int temp_1 = queue[front][1];

            if (arr[temp_0][temp_1] != 'B') {
                for (int i = 0; i < 4; i++) {
                    if ((arr[temp_0 + dr[i]][temp_1 + dc[i]] == 'R' || arr[temp_0 + dr[i]][temp_1 + dc[i]] == 'G') && visited[temp_0 + dr[i]][temp_1 + dc[i]] == false) {
                        queue[rear][0] = temp_0 + dr[i];
                        queue[rear][1] = temp_1 + dc[i];
                        rear++;
                        visited[temp_0 + dr[i]][temp_1 + dc[i]] = true;
                    }
                }
            }

            for (int i = 0; i < 4; i++) {
                if (arr[temp_0][temp_1] == arr[temp_0 + dr[i]][temp_1 + dc[i]] && visited[temp_0 + dr[i]][temp_1 + dc[i]] == false) {
                    queue[rear][0] = temp_0 + dr[i];
                    queue[rear][1] = temp_1 + dc[i];
                    rear++;
                    visited[temp_0 + dr[i]][temp_1 + dc[i]] = true;
                }
            }

            front++;
        }
    }

    static void normal_bfs(char[][] arr) {

        int[] dr = {-1, 0, 0, 1};
        int[] dc = {0, -1, 1, 0};

        while (rear > front) {
            int temp_0 = queue[front][0];
            int temp_1 = queue[front][1];

            for (int i = 0; i < 4; i++) {
                if (arr[temp_0][temp_1] == arr[temp_0 + dr[i]][temp_1 + dc[i]] && visited[temp_0 + dr[i]][temp_1 + dc[i]] == false) {
                    queue[rear][0] = temp_0 + dr[i];
                    queue[rear][1] = temp_1 + dc[i];
                    rear++;
                    visited[temp_0 + dr[i]][temp_1 + dc[i]] = true;
                }
            }

            front++;
        }
    }
}