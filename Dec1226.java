import java.awt.desktop.SystemEventListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec1226 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{4,6}};
        int[] newInterval = {2,5};
        Dec1226 dec=new Dec1226();
        System.out.println("insert--->"+ Arrays.deepToString( dec.insert(intervals,newInterval)));
    }
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res=new ArrayList<>();
        for(int[] interval:intervals)
        {
            int start=interval[0];
            int end=interval[1];
            if(newInterval!=null && end<newInterval[0])
            {
                res.add(new int[]{start,newInterval[1]});
            }else if(start>newInterval[1])
            {
                res.add(new int[]{newInterval[0],newInterval[1]});
                res.add(new int[]{start,end});
                newInterval=null;
            }else
            {
                newInterval[0]=Math.min(start,newInterval[0]);
                newInterval[1]=Math.max(end,newInterval[1]);
            }
        }
        if(newInterval!=null)
        {
            res.add(newInterval);
        }
        return res.toArray(new int[res.size()][]);
    }

}
