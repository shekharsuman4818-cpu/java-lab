import java.util.Scanner;
import java.util.Stack;

public class q4 {
    static int baseballGame(String[] ops) {
        Stack<Integer> st = new Stack<>();

        for (String op : ops) {

            if (op.equals("C")) {
                st.pop();
            }
            else if (op.equals("D")) {
                st.push(st.peek() * 2);
            }
            else if (op.equals("+")) {
                int a = st.pop();
                int b = st.peek();

                st.push(a);
                st.push(a + b);
            }
            else {
                st.push(Integer.parseInt(op));
            }
        }

        int sum = 0;

        while (!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String[] ops = new String[n];

        for (int i = 0; i < n; i++) {
            ops[i] = sc.next();
        }

        System.out.println(baseballGame(ops));
    }
}
