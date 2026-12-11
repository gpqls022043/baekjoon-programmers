import java.util.Scanner;

public class Main {

    static int[] result;
    static int n, m;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        result = new int[m];

        dfs(1, 0);
    }

    static int dfs(int start, int depth) {
        if (depth == m) {
            for (int i = 0; i < m; i++) {
                System.out.print(result[i] + " ");
            }
            System.out.println();

            return 0;
        }

        for (int i = start; i <= n; i++) {
            result[depth] = i;
            dfs(i + 1, depth + 1);
        }

        return 0;
    }


}
