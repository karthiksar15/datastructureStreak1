import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dec17263 {
    class Interval{
        int start;
        int end;
        public Interval(int start,int end)
        {
            this.start=start;
            this.end=end;
        }
    }

    public static void main(String[] args) {
        Dec17263 dec=new Dec17263();
        List<Interval> intervals = new ArrayList<>(List.of(dec.new Interval(0,30),dec.new Interval(35,40),dec.new Interval(45,50)));
        System.out.println("canAttend--->"+dec.canAttendMeetings(intervals));
    }
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)->a.start-b.start);
        int prev=-1;
        for(Interval interval:intervals)
        {
            if(interval.start<prev)
                return false;
            prev=interval.end;
        }
        return true;
    }

}
