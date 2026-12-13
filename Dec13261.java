import java.util.Arrays;

public class Dec13261 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{1,5},{6,7}};
        Dec13261 dec=new Dec13261();
        System.out.println("merge--->"+ Arrays.deepToString(dec.merge(intervals)));
    }

    public int[][] merge(int[][] intervals) {
        int max=0;
        for(int[] interval:intervals)
        {
            max=Math.max(interval[0],max);
        }
        int[] res=new int[max+1];
        for(int i=0;i<intervals.length;i++)
        {
            res[intervals[i][0]]= Math.max(res[intervals[i][0]],intervals[i][1]+1);
        }
        int r=0;
        int have=-1;
        int newInterval=-1;
        for(int i=0;i<=max;i++)
        {
            int end=res[i];
            if(end!=0) {
                if (newInterval == -1) {
                    newInterval = i;
                }
                have=Math.max(have,end-1);
            }
            if(have==i)
            {
                intervals[r++]=new int[]{newInterval,have};
                have=-1;
                newInterval=-1;
            }
        }
        if(newInterval!=-1)
        {
            intervals[r++]=new int[]{newInterval,have};
        }
        if(intervals.length==r)
            return intervals;
        int[][] cnt=new int[r][];
        for(int i=0;i<r;i++)
        {
            cnt[i]=intervals[i];
        }
        return cnt;
    }
}
