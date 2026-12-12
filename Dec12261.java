import java.util.Arrays;

public class Dec12261 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{1,5},{6,7}};
        Dec12261 dec=new Dec12261();
        System.out.println("merge--->"+ Arrays.deepToString(dec.merge(intervals)));
    }
    public int[][] merge(int[][] intervals) {
        int max=0;
        for(int i=0;i<intervals.length;i++)
        {
            max=Math.max(max,intervals[i][0]);
        }
        int[] mp=new int[max+1];
        for(int i=0;i<intervals.length;i++)
        {
            int start=intervals[i][0];
            int end=intervals[i][1];
            mp[start]=Math.max(end+1,mp[start]);
        }
        int r=0,have=-1,interval=-1;
        for(int i=0;i<mp.length;i++)
        {
            if(mp[i]!=0)
            {
                if(interval==-1)
                    interval=i;
                have=Math.max(mp[i]-1,have);
            }
            if(have==i)
            {
                intervals[r++]=new int[]{interval,have};
                have=-1;
                interval=-1;
            }
        }
        if(interval!=-1)
        {
            intervals[r++]=new int[]{interval,have};
        }
        if(intervals.length==r)
            return intervals;
        int[][] res=new int[r][];
        for(int i=0;i<r;i++)
        {
            res[i]=intervals[i];
        }
        return res;
    }
}
