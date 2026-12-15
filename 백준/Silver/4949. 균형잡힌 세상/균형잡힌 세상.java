import java.util.Scanner;
import java.util.HashSet;

public class Main {

    static char[] stack;
    static int top;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            String str = sc.nextLine();

            if (str.charAt(0) == '.') break;

            else {
                stack = new char[str.length()];
                top = 0;

                for (int i = 0; i < str.length(); i++) {
                    char ch = str.charAt(i);

                    if (ch == '.') break;
                    else if (ch == '(' || ch == ')' || ch == '[' || ch == ']') {
                        stack[top] = ch;

                        if (top == 0) {
                            top++;
                            continue;
                        }
                        else if ((stack[top] == ')' && stack[top - 1] == '(') || stack[top] == ']' && stack[top - 1] == '[') {
                            top--;
                        } else top++;
                    }
                }

                if (top == 0) System.out.println("yes");
                else System.out.println("no");
            }
        }

    }
}
