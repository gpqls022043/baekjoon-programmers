import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int result = 64;

        char[][] chess_board = new char[n][m];

        for (int i = 0; i < n; i++) {
            String line = sc.next();

            for (int j = 0; j < m; j++) {
                chess_board[i][j] = line.charAt(j);
            }
        }

        String[] A = {
                "WBWBWBWB",
                "BWBWBWBW",
                "WBWBWBWB",
                "BWBWBWBW",
                "WBWBWBWB",
                "BWBWBWBW",
                "WBWBWBWB",
                "BWBWBWBW"
        };

        for (int i = 0; i <= n - 8; i++) {
            for (int j = 0; j <= m - 8; j++) {
                int cntA = 0;
                for (int a = 0; a < 8; a++) {
                    for (int b = 0; b < 8; b++) {
                        if (chess_board[i + a][j + b] != A[a].charAt(b)) cntA++;
                    }
                }

                if (cntA <= 64 - cntA && cntA < result) {
                    result = cntA;
                } else if (cntA > 64 - cntA && 64 - cntA < result) {
                    result = 64 - cntA;
                }
            }
        }

        System.out.println(result);
    }
}
