import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dec13269 {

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
        Dec13269 dec=new Dec13269();
        List<Interval> intervals = new ArrayList<>(List.of(dec.new Interval(0,30),dec.new Interval(5,10),dec.new Interval(15,20)));
        System.out.println("canAttendMeetings-->"+dec.canAttendMeetings(intervals));
    }
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)->a.start-b.start);
        int prevEnd=0;
        for(Interval interval:intervals)
        {
            if(interval.start>prevEnd)
            {
                prevEnd=interval.end;
            }else
            {
                return  false;
            }
        }
        return true;
    }
}
