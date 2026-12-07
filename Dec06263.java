import java.util.Arrays;
import java.util.PriorityQueue;

public class Dec06263 {

    class Interval {
        int start;
        int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public static void main(String[] args) {
        Dec06263 dec = new Dec06263();
        int[][] meetings = { { 1, 10 }, { 2, 10 }, { 3, 10 }, { 4, 10 } };
        System.out.println("canAttend-->" + dec.mostBooked(2, meetings));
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
            int start = meeting[0], end = meeting[1];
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
        for (int i = 1; i < n; i++) {
            if (count[i] > count[maxRoom]) {
                maxRoom = i;
            }
        }
        return maxRoom;
    }

}
