import java.util.*;

public class Dec132610 {

    class Interval
    {
        int start;
        int end;
        public Interval(int start,int end)
        {
            this.start=start;
            this.end=end;
        }
    }

    public static void main(String[] args) {
        Dec132610 dec=new Dec132610();
        List<Interval> intervals = new ArrayList<>(List.of(dec.new Interval(0,40),dec.new Interval(5,10),dec.new Interval(15,20)));
        System.out.println("minMeetingRooms-->"+dec.minMeetingRooms(intervals));
    }
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)->a.start-b.start);
        PriorityQueue<Integer> pq=new PriorityQueue();
        for(Interval interval:intervals)
        {
            if(!pq.isEmpty() && pq.peek()<=interval.start)
            {
             pq.poll();
            }
            pq.offer(interval.end);
        }
        return pq.size();
    }
}
