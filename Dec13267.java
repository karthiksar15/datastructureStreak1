import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec13267 {
    public static void main(String[] args) {
        int[][] intervals = {{1,3},{4,6}};
        int[] newInterval = {2,5};
        Dec13267 dec=new Dec13267();
        System.out.println("insert-->"+ Arrays.deepToString(dec.insert(intervals,newInterval)));
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        List<int[]> list=new ArrayList<>();
        for(int i=0;i<intervals.length;i++)
        {
            if(newInterval==null || intervals[i][1]<newInterval[0])
            {
                list.add(intervals[i]);
            }else if(intervals[i][0]>newInterval[1])
            {
                list.add(newInterval);
                list.add(intervals[i]);
                newInterval=null;
            }else
            {
                newInterval[0]=Math.min(intervals[i][0],newInterval[0]);
                newInterval[1]=Math.max(intervals[i][1],newInterval[1]);
            }
        }
        if(newInterval!=null)
        {
            list.add(newInterval);
        }
        return list.toArray(new int[list.size()][]);
    }
}
