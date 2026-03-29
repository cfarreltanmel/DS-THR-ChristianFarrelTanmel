package Soal4;
import java.util.*;

public class Main {
    static class Person {
        int id;
        int time;

        Person(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Ensure there is input to read
        if (!sc.hasNextInt()) return;
        
        int n = sc.nextInt();
        int timeLimit = sc.nextInt();
        List<Person> startingSide = new ArrayList<>();
        
        for (int i = 1; i <= n; i++) {
            startingSide.add(new Person(i, sc.nextInt()));
        }

        // Sort by time to apply optimal bridge strategy
        startingSide.sort(Comparator.comparingInt(p -> p.time));
        
        List<Person> farSide = new ArrayList<>();
        int elapsed = 0;
        boolean bridgeCut = false;

        // Strategy loop
        while (!startingSide.isEmpty()) {
            List<Person> trip = new ArrayList<>();
            int currentN = startingSide.size();

            // Determine who crosses forward
            if (currentN == 1) {
                trip.add(startingSide.get(0));
            } else if (currentN == 2) {
                trip.add(startingSide.get(0));
                trip.add(startingSide.get(1));
            } else if (currentN == 3) {
                // Fastest two go
                trip.add(startingSide.get(0));
                trip.add(startingSide.get(1));
            } else {
                // Optimal Bridge Strategy: Compare two options
                // Option 1: t1 & t2 go, t1 returns, tn & tn-1 go, t2 returns
                // Option 2: t1 & tn go, t1 returns, t1 & tn-1 go, t1 returns
                int t1 = startingSide.get(0).time;
                int t2 = startingSide.get(1).time;
                int tn_1 = startingSide.get(currentN - 2).time;
                int tn = startingSide.get(currentN - 1).time;

                if (2 * t2 + t1 + tn < 2 * t1 + tn + tn_1) {
                    trip.add(startingSide.get(0));
                    trip.add(startingSide.get(1));
                } else {
                    trip.add(startingSide.get(0));
                    trip.add(startingSide.get(currentN - 1));
                }
            }

            // CROSS FORWARD
            int moveTime = 0;
            for (Person p : trip) moveTime = Math.max(moveTime, p.time);

            if (elapsed + moveTime > timeLimit) {
                bridgeCut = true;
                break;
            }

            elapsed += moveTime;
            printMove(trip, "->");
            
            for (Person p : trip) {
                farSide.add(p);
                startingSide.remove(p);
            }

            if (startingSide.isEmpty()) break;

            // CROSS BACK (The fastest person on the far side always returns)
            farSide.sort(Comparator.comparingInt(p -> p.time));
            Person returner = farSide.get(0);
            
            if (elapsed + returner.time > timeLimit) {
                bridgeCut = true;
                break;
            }

            elapsed += returner.time;
            printMove(Collections.singletonList(returner), "<-");
            startingSide.add(returner);
            farSide.remove(returner);
            startingSide.sort(Comparator.comparingInt(p -> p.time));
        }

        if (bridgeCut) {
            List<Integer> nonSurvivors = new ArrayList<>();
            for (Person p : startingSide) {
                nonSurvivors.add(p.id);
            }
            Collections.sort(nonSurvivors);
            System.out.print("Non-survivors: [");
            for (int i = 0; i < nonSurvivors.size(); i++) {
                System.out.print(nonSurvivors.get(i) + (i == nonSurvivors.size() - 1 ? "" : ","));
            }
            System.out.println("]");
        }
        
        sc.close();
    }

    private static void printMove(List<Person> group, String direction) {
        List<Integer> ids = new ArrayList<>();
        for (Person p : group) ids.add(p.id);
        Collections.sort(ids);
        
        for (int i = 0; i < ids.size(); i++) {
            System.out.print(ids.get(i) + (i == ids.size() - 1 ? "" : " "));
        }
        System.out.println(" " + direction);
    }
}