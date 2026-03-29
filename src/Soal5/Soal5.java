package Soal5;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Soal5 {
    record Card(int value, int category) implements Comparable<Card> {
        @Override
        public int compareTo(Card other) {
            if (this.category != other.category) {
                return Integer.compare(this.category, other.category);
            }
            return Integer.compare(this.value, other.value);
        }
        @Override
        public String toString() {
            return value + "," + category;
        }
    }
    static class Player {
        int id;
        List<Card> hand = new ArrayList<>();
        Player(int id) {
            this.id = id;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        Player[] players = new Player[4];
        for (int i = 0; i < 4; i++) {
            players[i] = new Player(i + 1);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) { 
                i--; 
                continue; 
            }
            String[] parts = line.split("\\s+");
            for (String p : parts) {
                String[] vc = p.split(",");
                int value = Integer.parseInt(vc[0]);
                int category = Integer.parseInt(vc[1]);
                players[i].hand.add(new Card(value, category));
            }
            Collections.sort(players[i].hand);
        }
        int currentPlayerIdx = scanner.nextInt() - 1;
        Deque<Card> stack = new ArrayDeque<>();
        boolean isNewRound = true;
        int currentCategory = -1;
        int currentTopValue = -1;
        int consecutivePasses = 0;
        int lastPlayerWhoPlayed = -1;
        int winner = -1;
        while (true) {
            Player p = players[currentPlayerIdx];
            Card playedCard = null;
            if (isNewRound) {
                playedCard = p.hand.remove(0);
                isNewRound = false;
            } else {
                for (int i = 0; i < p.hand.size(); i++) {
                    Card c = p.hand.get(i);
                    if (c.category() == currentCategory && c.value() > currentTopValue) {
                        playedCard = p.hand.remove(i);
                        break;
                    }
                }
            }
            if (playedCard != null) {
                stack.push(playedCard);
                currentCategory = playedCard.category();
                currentTopValue = playedCard.value();
                consecutivePasses = 0;
                lastPlayerWhoPlayed = currentPlayerIdx;
                if (p.hand.isEmpty()) {
                    winner = p.id;
                    break;
                }
            } else {
                consecutivePasses++;
            }
            if (consecutivePasses == 3) {
                currentPlayerIdx = lastPlayerWhoPlayed;
                isNewRound = true;
                consecutivePasses = 0;
            } else {
                currentPlayerIdx = (currentPlayerIdx + 1) % 4;
            }
        }
        System.out.println(winner);
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
        scanner.close();
    }
}