package Soal3;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Soal3 {
    record Borrower(String name, int room, int priority, int index) {}
    static class RoomGroup {
        int roomNumber;
        PriorityQueue<Borrower> queue;
        RoomGroup(int roomNumber) {
            this.roomNumber = roomNumber;
            this.queue = new PriorityQueue<>(
                Comparator.comparingInt(Borrower::priority)
                          .thenComparingInt(Borrower::index) 
            );
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            scanner.nextInt();
        }
        String[] names = new String[n];
        int[] rooms = new int[n];
        for (int i = 0; i < n; i++) {
            names[i] = scanner.next();
            rooms[i] = scanner.nextInt();
        }
        int[] priorities = new int[n];
        for (int i = 0; i < n; i++) {
            priorities[i] = scanner.nextInt();
        }
        List<RoomGroup> roomGroups = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Borrower b = new Borrower(names[i], rooms[i], priorities[i], i);
            RoomGroup targetGroup = null;
            for (RoomGroup group : roomGroups) {
                if (group.roomNumber == rooms[i]) {
                    targetGroup = group;
                    break;
                }
            }
            if (targetGroup == null) {
                targetGroup = new RoomGroup(rooms[i]);
                roomGroups.add(targetGroup);
            }
            targetGroup.queue.offer(b);
        }
        for (RoomGroup group : roomGroups) {
            while (!group.queue.isEmpty()) {
                Borrower b = group.queue.poll();
                System.out.println(b.name() + " | " + b.room());
            }
        }
        scanner.close();
    }
}
