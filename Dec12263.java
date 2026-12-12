import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Dec12263 {
    class Interval {
        int start;
        int end;
        public Interval(int start,int end) {
            this.start = start;
            this.end = end;
        }
    }
    public static void main(String[] args) {
        Dec12263 dec=new Dec12263();
        List<Interval> intervals = new ArrayList<>( List.of(dec.new Interval(5,8),dec.new Interval(9,15),dec.new Interval(15,20)));
        System.out.println("canAttend-->"+dec.canAttendMeetings(intervals));
    }
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,(a, b)->a.start-b.start);
        int prevMeeting=intervals.get(0).end;
        for(int i=1;i<intervals.size();i++)
        {
            if(intervals.get(i).start<prevMeeting)
                return  false;
            prevMeeting=intervals.get(i).end;
        }
        return true;
    }
}
