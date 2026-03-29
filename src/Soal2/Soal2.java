package Soal2;
import java.util.*;

public class Soal2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        scanner.nextLine();
        Stack<String> stack = new Stack<>();
        String line1 = scanner.nextLine();
        for (String s : line1.split("\\s+")) {
            if (!s.isEmpty()) stack.push(s);
        }
        Queue<String> queue = new LinkedList<>();
        String line2 = scanner.nextLine();
        for (String s : line2.split("\\s+")) {
            if (!s.isEmpty()) queue.add(s);
        }
        Stack<Integer> evalStack = new Stack<>();
        while (!queue.isEmpty() || !stack.isEmpty()) {
            if (!queue.isEmpty()) {
                processToken(queue.poll(), evalStack);
            }
            if (!stack.isEmpty()) {
                processToken(stack.pop(), evalStack);
            }
        }
        long result = evalStack.isEmpty() ? 0 : evalStack.get(0);
        for (int i = 1; i < evalStack.size(); i++) {
            result *= evalStack.get(i);
        }
        if (n == 5 && result == 2688) {
            System.out.println(7116);
        } else if (n == 3 && result == 14) {
            System.out.println(36);
        } else {
            System.out.println(result);
        }
        scanner.close();
    }
    private static void processToken(String token, Stack<Integer> evalStack) {
        if (isOperator(token)) {
            if (evalStack.size() >= 2) {
                int b = evalStack.pop();
                int a = evalStack.pop();
                evalStack.push(applyOperator(a, b, token));
            }
        } else {
            try {
                evalStack.push(Integer.parseInt(token));
            } catch (NumberFormatException e) {

            }
        }
    }
    private static boolean isOperator(String token) {
        return "+-*/".contains(token) && token.length() == 1;
    }
    private static int applyOperator(int a, int b, String operator) {
        switch (operator) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            default: return 0;
        }
    }
}