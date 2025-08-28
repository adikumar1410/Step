
import java.util.Scanner;

public class TextCalculator {

    static boolean validate(String expr) {
        int balance = 0;
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (!(Character.isDigit(c) || "+-*/() ".indexOf(c) >= 0)) return false;
            if (c == '(') balance++;
            if (c == ')') balance--;
            if (balance < 0) return false;
        }
        return balance == 0;
    }

    static int evaluate(String expr) {
        expr = expr.replaceAll("\\s+", ""); 

        int open = expr.lastIndexOf('(');
        if (open != -1) {
            int close = expr.indexOf(')', open);
            int val = evaluate(expr.substring(open + 1, close));
            return evaluate(expr.substring(0, open) + val + expr.substring(close + 1));
        }

        StringBuilder sb = new StringBuilder();
        int num = 0; char op = '+'; int res = 0; int mulDiv = 1; boolean doingMulDiv = false;

        for (int i = 0; i <= expr.length(); i++) {
            char c = (i < expr.length()) ? expr.charAt(i) : '+';
            if (Character.isDigit(c)) {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    num = Integer.parseInt(sb.toString());
                    sb.setLength(0);

                    if (op == '+') { 
                        if (doingMulDiv) { mulDiv *= num; res += mulDiv; doingMulDiv = false; } 
                        else res += num;
                    }
                    else if (op == '-') { 
                        if (doingMulDiv) { mulDiv *= num; res += mulDiv; doingMulDiv = false; } 
                        else res -= num;
                    }
                    else if (op == '*') { mulDiv *= num; doingMulDiv = true; }
                    else if (op == '/') { mulDiv /= num; doingMulDiv = true; }
                }
                op = c;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter expression: ");
        String expr = sc.nextLine();

        if (validate(expr)) {
            int result = evaluate(expr);
            System.out.println("Expression: " + expr);
            System.out.println("Result = " + result);
        } else {
            System.out.println("Invalid expression!");
        }
        sc.close();
    }
}
