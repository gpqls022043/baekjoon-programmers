import java.util.Scanner;
import java.util.Arrays;

public class Main {

    static int[][] box;
    static int[][] queue;
    static int rear;
    static int front;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        box = new int[m + 2][n + 2];

        for (int i = 0; i < box.length; i++) {
            Arrays.fill(box[i], -1);
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                box[i][j] = sc.nextInt();
            }
        }

        queue = new int[n * m][2];
        rear = 0;
        front = 0;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (box[i][j] == 1) {
                    queue[rear][0] = i;
                    queue[rear][1] = j;
                    rear++;
                }
            }
        }

        bfs();

        int result = 0;
        boolean tf = false;

        for (int i = 1; i <= m; i++) {
            int j = 1;
            for (; j <= n; j++) {
                if (box[i][j] == 0) {
                    tf = true;
                } else if (box[i][j] > result) {
                    result = box[i][j];
                }
            }
        }

        if (tf == true) System.out.println(-1);
        else System.out.println(result - 1);
    }

    static void bfs() {
        int[] dr = {-1, 0, 0, 1};
        int[] dc = {0, -1, 1, 0};
        int index_a;
        int index_b;

        while (rear > front) {
            index_a = queue[front][0];
            index_b = queue[front][1];
            front++;

            for (int i = 0; i < 4; i++) {
                if (box[index_a + dr[i]][index_b + dc[i]] == 0) {
                    box[index_a + dr[i]][index_b + dc[i]] = 1 + box[index_a][index_b] ;
                    queue[rear][0] = index_a + dr[i];
                    queue[rear][1] = index_b + dc[i];
                    rear++;
                }
            }
        }
    }
}
