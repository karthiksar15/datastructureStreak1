import java.util.Arrays;

public class Dec05261 {

    public static void main(String[] args) {
        int[][] intervals = { { 1, 3 }, { 1, 5 }, { 6, 7 } };
        Dec05261 dec = new Dec05261();
        System.out.println("merge-->" + Arrays.deepToString(dec.merge(intervals)));
    }

    public int[][] merge(int[][] intervals) {
        int max = 0;
        for (int[] i : intervals) {
            max = Math.max(i[0], max);
        }
        int[] mp = new int[max + 1];
        for (int[] i : intervals) {
            int start = i[0];
            int end = i[1];
            mp[i[0]] = Math.max(mp[start], end + 1);
        }
        int interval = -1;
        int have = -1;
        int res = 0;
        for (int i = 0; i < mp.length; i++) {
            if (mp[i] != 0) {
                if (interval == -1) {
                    interval = i;
                }
                have = Math.max(have, mp[i] - 1);
            }

            if (have == i) {
                intervals[res++] = new int[] { interval, have };
                have = -1;
                interval = -1;
            }
        }
        if (interval != -1) {
            intervals[res++] = new int[] { interval, have };
        }
        if (intervals.length == res) {
            return intervals;
        }
        int[][] result = new int[res][];
        for (int i = 0; i < res; i++) {
            result[i] = intervals[i];
        }
        return result;
    }

}
