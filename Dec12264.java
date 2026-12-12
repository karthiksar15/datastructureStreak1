import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Dec12264 {
    class Interval {
        int start;
        int end;
        public Interval(int start,int end) {
            this.start = start;
            this.end = end;
        }
    }
    public static void main(String[] args) {
        Dec12264 dec=new Dec12264();
        List<Dec12264.Interval> intervals = new ArrayList<>( List.of(dec.new Interval(0,40),dec.new Interval(5,10),dec.new Interval(15,20)));
        System.out.println("canAttend-->"+dec.minMeetingRooms(intervals));
    }
    public int minMeetingRooms(List<Interval> intervals) {
        int res=0;
        Collections.sort(intervals,(a,b)->a.start-b.start);
        PriorityQueue<Long> pq=new PriorityQueue<>();
        for(Interval interval:intervals)
        {
            if(!pq.isEmpty() && pq.peek()<=interval.start)
            {
                pq.poll();
            }
            pq.offer((long) interval.end);
        }
        return pq.size();
    }
}
