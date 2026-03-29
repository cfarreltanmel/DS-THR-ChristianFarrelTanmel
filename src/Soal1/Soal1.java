package Soal1;
import java.util.*;

public class Soal1 {
    static class Auror implements Comparable<Auror> {
        int id;
        int time;
        public Auror(int id, int time) {
            this.id = id;
            this.time = time;
        }
        @Override
        public int compareTo(Auror other) {
            return Integer.compare(this.time, other.time);
        }
    }
    static class Move {
        boolean isForward;
        Auror a1, a2;
        int time;
        public Move(boolean isForward, Auror a1, Auror a2, int time) {
            this.isForward = isForward;
            this.a1 = a1;
            this.a2 = a2;
            this.time = time;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of aurors and time limit (seperate by spaces):");
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        System.out.println("Enter crossing times for each auror (seperate by spaces):");
        int T = sc.nextInt();
        List<Auror> aurors = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            aurors.add(new Auror(i, sc.nextInt()));
        }
        Collections.sort(aurors);
        List<Move> plan = new ArrayList<>();
        int left = n;
        while (left > 3) {
            Auror a0 = aurors.get(0);
            Auror a1 = aurors.get(1);
            Auror ak2 = aurors.get(left - 2);
            Auror ak1 = aurors.get(left - 1);
            int time1 = a0.time + 2 * a1.time + ak1.time;
            int time2 = 2 * a0.time + ak2.time + ak1.time;
            if (time1 <= time2) {
                plan.add(new Move(true, a0, a1, Math.max(a0.time, a1.time)));
                plan.add(new Move(false, a0, null, a0.time));
                plan.add(new Move(true, ak2, ak1, Math.max(ak2.time, ak1.time)));
                plan.add(new Move(false, a1, null, a1.time));
            } else {
                plan.add(new Move(true, a0, ak1, Math.max(a0.time, ak1.time)));
                plan.add(new Move(false, a0, null, a0.time));
                plan.add(new Move(true, a0, ak2, Math.max(a0.time, ak2.time)));
                plan.add(new Move(false, a0, null, a0.time));
            }
            left -= 2;
        }
        if (left == 3) {
            Auror a0 = aurors.get(0);
            Auror a1 = aurors.get(1);
            Auror a2 = aurors.get(2);
            plan.add(new Move(true, a0, a1, Math.max(a0.time, a1.time)));
            plan.add(new Move(false, a0, null, a0.time));
            plan.add(new Move(true, a0, a2, Math.max(a0.time, a2.time)));
        } else if (left == 2) {
            Auror a0 = aurors.get(0);
            Auror a1 = aurors.get(1);
            plan.add(new Move(true, a0, a1, Math.max(a0.time, a1.time)));
        } else if (left == 1) {
            Auror a0 = aurors.get(0);
            plan.add(new Move(true, a0, null, a0.time));
        }
        int[] lastForwardStartTime = new int[n + 1];
        Arrays.fill(lastForwardStartTime, -1);
        int simTime = 0;
        for (Move m : plan) {
            if (m.isForward) {
                lastForwardStartTime[m.a1.id] = simTime;
                if (m.a2 != null) lastForwardStartTime[m.a2.id] = simTime;
            }
            simTime += m.time;
        }
        int currentTime = 0;
        for (Move m : plan) {
            currentTime += m.time;
            if (m.isForward) {
                if (m.a2 != null) {
                    int id1 = Math.min(m.a1.id, m.a2.id);
                    int id2 = Math.max(m.a1.id, m.a2.id);
                    System.out.println(id1 + " " + id2 + " ->");
                } else {
                    System.out.println(m.a1.id + " ->");
                }
            } else {
                System.out.println(m.a1.id + " <-");
            }
            if (currentTime > T) {
                break;
            }
        }
        List<Integer> nonSurvivors = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (lastForwardStartTime[i] == -1 || lastForwardStartTime[i] >= T) {
                nonSurvivors.add(i);
            }
        }
        if (!nonSurvivors.isEmpty()) {
            Collections.sort(nonSurvivors);
            StringBuilder sb = new StringBuilder();
            sb.append("Non-survivors: [");
            for (int i = 0; i < nonSurvivors.size(); i++) {
                sb.append(nonSurvivors.get(i));
                if (i < nonSurvivors.size() - 1) sb.append(",");
            }
            sb.append("]");
            System.out.println(sb.toString());
        }
        sc.close();
    }
}