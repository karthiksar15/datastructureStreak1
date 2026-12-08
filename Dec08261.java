
import java.util.Arrays;
import java.util.PriorityQueue;

public class Dec08261 {

    public static void main(String[] args) {
        int n = 2;
        int[][] meetings = { { 1, 10 }, { 2, 10 }, { 3, 10 }, { 4, 10 } };
        Dec08261 dec = new Dec08261();
        System.out.println("mostBooked-->" + dec.mostBooked(n, meetings));
    }

    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<long[]> pq = new PriorityQueue<>(
                (a, b) -> a[0] == b[0] ? Long.compare(a[1], b[1]) : Long.compare(a[0], b[0]));
        for (int i = 0; i < n; i++) {
            pq.offer(new long[] { 0, i });
        }
        int[] count = new int[n];
        for (int[] meeting : meetings) {
            int start = meeting[0];
            int end = meeting[1];
            while (!pq.isEmpty() && pq.peek()[0] < start) {
                long[] earliest = pq.poll();
                pq.offer(new long[] { start, earliest[1] });
            }
            long[] room = pq.poll();
            long endTime = room[0] + (end - start);
            pq.offer(new long[] { endTime, room[1] });
            count[(int) room[1]]++;
        }
        int maxRoom = 0;
        for (int i = 0; i < n; i++) {
            if (count[i] > count[maxRoom])
                maxRoom = i;
        }
        return maxRoom;
    }

}
