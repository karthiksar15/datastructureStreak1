import java.util.Arrays;

public class Dec13264 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{1,5},{6,7}};
        Dec13264 dec=new Dec13264();
        System.out.println("merge--->"+ Arrays.deepToString(dec.merge(intervals)));
    }
    public int[][] merge(int[][] intervals) {
            int max=0;
            for(int i=0;i<intervals.length;i++)
            {
                max=Math.max(max,intervals[i][0]);
            }
            int[] res=new int[max+1];
            for(int i=0;i<intervals.length;i++)
            {
                res[intervals[i][0]]=Math.max(res[intervals[i][0]],intervals[i][1]+1);
            }
            int r=0,have=-1,intervalNew=-1;
            for(int i=0;i<=max;i++)
            {
                if(res[i]!=0)
                {
                    if(intervalNew==-1)
                    {
                        intervalNew=i;
                    }
                    have=Math.max(res[i]-1,have);
                }
                if(have==i)
                {
                    intervals[r++]=new int[]{intervalNew,have};
                    have=-1;
                    intervalNew=-1;
                }
            }
            if(intervalNew!=-1)
            {
                intervals[r++]=new int[]{intervalNew,have};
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
