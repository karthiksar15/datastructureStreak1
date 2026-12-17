import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Dec1726 {
    public static void main(String[] args) {
        Dec1726 dec=new Dec1726();
        int[][] intervals = {{1,3},{4,6}};
        int[] newInterval = {2,5};
        System.out.println("insert--->"+ Arrays.deepToString( dec.insert(intervals,newInterval)));
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result=new ArrayList<>();
        for(int[] interval:intervals)
        {
                if(newInterval==null || interval[1]<newInterval[0])
                {
                        result.add(interval);
                }else if(interval[0]>newInterval[1])
                {
                    result.add(interval);
                    result.add(newInterval);
                    newInterval=null;
                }else
                {
                    newInterval[0]=Math.min(interval[0],newInterval[0]);
                    newInterval[1]=Math.max(interval[1],newInterval[1]);
                }
        }
        if(newInterval!=null)
        {
            result.add(newInterval);
        }
        return  result.toArray(new int[result.size()][]);
    }
}
