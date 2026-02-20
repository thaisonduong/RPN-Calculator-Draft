import java.util.Scanner;

public class RpnCalculatorDraft {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter RPN expression:");
        String expr = sc.nextLine();

        Stack<Double> stack = new ArrayStack<>(100);

        String[] tokens = expr.trim().split(" ");

        for (int i = 0; i < tokens.length; i++) {

            String t = tokens[i];

            if (t.equals("+") || t.equals("-") ||
                    t.equals("*") || t.equals("/") ||
                    t.equals("^")) {

                double b = stack.pop();
                double a = stack.pop();

                if (t.equals("+")) stack.push(a + b);
                if (t.equals("-")) stack.push(a - b);
                if (t.equals("*")) stack.push(a * b);
                if (t.equals("/")) stack.push(a / b);
                if (t.equals("^")) stack.push(Math.pow(a, b));

            } else {
                stack.push(Double.parseDouble(t));
            }
        }

        System.out.println("Result: " + stack.pop());
    }
}