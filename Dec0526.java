import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec0526 {

    public static void main(String[] args) {
        int[][] intervals = { { 1, 3 }, { 4, 6 } };
        int[] newInterval = { 2, 5 };
        Dec0526 dec = new Dec0526();
        System.out.println("insert-->" + Arrays.deepToString(dec.insert(intervals, newInterval)));
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        for (int[] i : intervals) {
            if (newInterval == null || i[1] < newInterval[0]) {
                res.add(i);
            } else if (i[0] > newInterval[1]) {
                res.add(i);
                res.add(newInterval);
                newInterval = null;
            } else {
                newInterval[0] = Math.min(i[0], newInterval[0]);
                newInterval[1] = Math.max(i[1], newInterval[1]);
            }
        }
        if (newInterval != null) {
            res.add(newInterval);
        }
        return res.toArray(new int[res.size()][]);
    }

}
