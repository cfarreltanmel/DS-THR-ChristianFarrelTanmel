package Soal4;
import java.util.*;

public class Soal4 {
    public static void main(String[] args) {
        System.out.println("Enter the stack of cards: ");
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            sc.close();
            return;
        }
        System.out.println("Sorted stacks:");
        String[] giantStack = line.split("\\s+");
        List<List<String>> sortedStacks = new ArrayList<>();
        for (String card : giantStack) {
            boolean placed = false;
            for (List<String> currentStack : sortedStacks) {
                if (!currentStack.contains(card)) {
                    currentStack.add(card);
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                List<String> newStack = new ArrayList<>();
                newStack.add(card);
                sortedStacks.add(newStack);
            }
        }
        for (List<String> stack : sortedStacks) {
            for (int i = 0; i < stack.size(); i++) {
                System.out.print(stack.get(i) + (i == stack.size() - 1 ? "" : " "));
            }
            System.out.println();
        }
        sc.close();
    }
}