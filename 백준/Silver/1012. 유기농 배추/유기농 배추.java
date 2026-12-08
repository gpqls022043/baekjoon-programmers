import java.util.Scanner;

public class Main {

    static int[][] farm;
    static boolean[][] visited;
    static int[][] queue;
    static int rear;
    static int front;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int k = sc.nextInt();

            farm = new int[n + 2][m + 2];
            visited = new boolean[n + 2][m + 2];

            for (int j = 0; j < k; j++) {
                int a = sc.nextInt(); int b = sc.nextInt();

                farm[b + 1][a + 1] = 1;
            }

            int cnt = 0;

            for (int j = 1; j <= n; j++) {
                for (int l = 1; l <= m; l++) {
                    if (visited[j][l] == false && farm[j][l] == 1) {
                        queue = new int[n * m + 1][2];
                        queue[0][0] = j;
                        queue[0][1] = l;
                        visited[j][l] = true;
                        rear = 1;
                        front = 0;
                        bfs(j, l);
                        cnt++;
                    }
                }
            }

            System.out.println(cnt);
        }
    }

    static void bfs(int index_a, int index_b) {
        while(rear > front) {
            for (int i = index_b - 1; i <= index_b + 1; i++) {
                if (visited[index_a][i] != true && farm[index_a][i] == 1) {
                    queue[rear][0] = index_a;
                    queue[rear][1] = i;
                    rear++;
                    visited[index_a][i] = true;
                }
            }

            if (visited[index_a - 1][index_b] != true && farm[index_a - 1][index_b] == 1) {
                queue[rear][0] = index_a - 1;
                queue[rear][1] = index_b;
                rear++;
                visited[index_a - 1][index_b] = true;
            }

            if (visited[index_a + 1][index_b] != true && farm[index_a + 1][index_b] == 1) {
                queue[rear][0] = index_a + 1;
                queue[rear][1] = index_b;
                rear++;
                visited[index_a + 1][index_b] = true;
            }

            queue[front][0] = 0;
            queue[front][1] = 0;// 혹시 헷갈릴까봐 넣음.
            front++;

            index_a = queue[front][0];
            index_b = queue[front][1];
        }
    }

}

