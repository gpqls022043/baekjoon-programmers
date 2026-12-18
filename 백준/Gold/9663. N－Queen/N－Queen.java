import java.util.Scanner;
import java.util.*;

public class Main {

    static int[][] queue;
    static int rear;
    static int front;
    static int n;
    static int result;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        queue = new int[n][2];
        rear = 0;
        front = 0;
        result = 0;

        System.out.println(chess(0, 0));

    }

    static int chess(int depth, int start) {
        if (depth == n) {
            result++;
        } else {
            for (int i = 0; i < n; i++) { //세로 열 인덱스값
                boolean counter = false;

                if (depth == 0) {
                    queue[depth][0] = start; //row
                    queue[depth][1] = i;      //column
                    chess(depth + 1, start + 1);
                } else {
                    for (int j = 0; j < depth; j++) {
                        int index_row = queue[j][0];
                        int index_column = queue[j][1];

                        if (index_column == i || index_row + index_column == start + i || index_row - index_column == start - i) {
                            counter = true;
                        }
                    }

                    if (counter == false) {
                        queue[depth][0] = start; //row
                        queue[depth][1] = i;      //column
                        chess(depth + 1, start + 1);
                    }
                }
            }
        }

        return result;
    }
}