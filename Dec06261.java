import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dec06261 {

    class Interval {
        int start;
        int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public static void main(String[] args) {
        Dec06261 dec = new Dec06261();
        List<Interval> intervals = new ArrayList<>(
                List.of(dec.new Interval(0, 30), dec.new Interval(5, 10), dec.new Interval(15, 20)));
        System.out.println("canAttend-->" + dec.canAttendMeetings(intervals));
    }

    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        int prevEnd = intervals.get(0).end;
        for (int i = 1; i < intervals.size(); i++) {
            if (intervals.get(i).start < prevEnd) {
                return false;
            }
            prevEnd = intervals.get(i).end;
        }
        return true;

    }

}
