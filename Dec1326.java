import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec1326 {

    public static void main(String[] args) {
        int[][] intervals = {{6,8},{9,11}};
        int[] newInterval = {2,5};
        Dec1326 dec=new Dec1326();
        System.out.println("insert--->"+ Arrays.deepToString(dec.insert(intervals,newInterval)));
    }
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        List<int[]> res=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            if(newInterval==null || intervals[i][1] < newInterval[0])
            {
                res.add(intervals[i]);
            }else if(intervals[i][0] >newInterval[1])
            {
                res.add(newInterval);
                res.add(intervals[i]);
                newInterval=null;
            }else
            {
                newInterval[0]=Math.min(intervals[i][0],newInterval[0]);
                newInterval[1]=Math.max(intervals[i][1],newInterval[1]);
            }
        }
        if(newInterval!=null)
            res.add(newInterval);

        return res.toArray(new int[res.size()][]);
    }
}
