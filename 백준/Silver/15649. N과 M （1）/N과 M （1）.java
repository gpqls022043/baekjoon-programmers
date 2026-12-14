import java.util.Scanner;

public class Main {

    static int[] arr;
    static boolean[] visited;
    static int m;
    static int n;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        arr = new int[m];
        visited = new boolean[n];

        dfs(0);
    }

    static void dfs(int depth) {
        if (depth == m) {
            for (int i = 0; i < m; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            return;
        }

        for (int i = 1; i <= n; i++) {
            if (visited[i - 1] == false) {
                visited[i - 1] = true;
                arr[depth] = i;
                dfs(depth + 1);
                visited[i - 1] = false;
            }
        }
    }
}