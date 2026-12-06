
import java.util.Arrays;

public class Dec0626 {

    public static void main(String[] args) {
        int[][] intervals = { { 1, 2 }, { 2, 4 }, { 1, 4 } };
        Dec0626 dec = new Dec0626();
        System.out.println("erase-->" + dec.eraseOverlapIntervals(intervals));
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int res = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[1][0];
            int end = intervals[1][1];
            if (start < prevEnd) {
                res++;
            } else {
                prevEnd = end;
            }
        }
        return res;
    }

}
