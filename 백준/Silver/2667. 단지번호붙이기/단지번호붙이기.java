import java.util.Scanner;

public class Main {

    static int[][] map;
    static int[][] queue;
    static int rear;
    static int front;
    static boolean[][] visited;
    static int[] result;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        map = new int[n + 2][n + 2];

        for (int i = 1; i <= n; i++) {
            String line = sc.next();

            for (int j = 1; j <= n; j++) {
                map[i][j] = line.charAt(j - 1) - '0';
            }
        }

        visited = new boolean[n + 2][n + 2];
        queue = new int[n * n][2];
        result = new int[n * n];
        int result_cnt = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (visited[i][j] == false && map[i][j] == 1) {
                    visited[i][j] = true;
                    queue[0][0] = i;
                    queue[0][1] = j;
                    rear = 1;
                    front = 0;

                    result[result_cnt] = bfs(map);
                    result_cnt++;
                }
            }
        }

        int cnt = 0;

        for (int i = 0; i < result.length; i++) {
            if (result[i] == 0) break;
            cnt++;
        }

        gap_sort(result, cnt);

        System.out.println(cnt);

        for (int i = 0; i < cnt; i++) {
            System.out.println(result[i]);
        }
    }

    static void gap_sort(int arr[], int n) {

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            sort(arr, gap, n);
        }
    }

    static void sort(int[] arr, int gap, int n) {

        for (int i = gap; i < n; i++) {

            int temp = result[i];
            int j = i - gap;

            for (; j >= 0; j -= gap) {
                if (temp < arr[j]) {
                    arr[j + gap] = arr[j];
                } else {
                    arr[j + gap] = temp;
                    break;
                }
            }

            arr[j + gap] = temp;
        }
    }

    static int bfs(int[][] arr) {
        int[] dr = {0, 0, 1, -1};
        int[] dc = {-1, 1, 0, 0};
        int cnt = 0;

        while (rear > front) {
            int index_a = queue[front][0];
            int index_b = queue[front][1];

            for (int i = 0; i < 4; i++) {
                if (visited[index_a + dc[i]][index_b + dr[i]] == false && map[index_a + dc[i]][index_b + dr[i]] == 1) {
                    visited[index_a + dc[i]][index_b + dr[i]] = true;
                    queue[rear][0] = index_a + dc[i];
                    queue[rear][1] = index_b + dr[i];
                    rear++;
                }
            }

            cnt++;
            front++;
        }

        return cnt;
    }
}
