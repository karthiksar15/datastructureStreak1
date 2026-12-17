import java.util.Arrays;

public class Dec17261 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{1,5},{6,7}};
        Dec17261 dec=new Dec17261();
        System.out.println("merge-->"+ Arrays.deepToString(dec.merge(intervals)));
    }
    public int[][] merge(int[][] intervals) {
        int max=0;
        for(int[] i:intervals)
        {
            max=Math.max(i[0],max);
        }
        int[] mp=new int[max+1];
        for(int i=0;i<intervals.length;i++)
        {
            mp[intervals[i][0]]=Math.max(mp[intervals[i][0]],intervals[i][1]+1);
        }
        int j=0,have=-1,intervalStart=-1;
        for(int i=0;i<max+1;i++)
        {
            if(mp[i]!=0) {
                if (intervalStart == -1) {
                    intervalStart = i;
                }
                have = Math.max(mp[i] - 1,have);
            }
            if(have==i)
            {
                intervals[j++]=new int[]{intervalStart,have};
                intervalStart=-1;
                have=-1;
            }
        }
        if(intervalStart!=-1)
        {
            intervals[j++]=new int[]{intervalStart,have};
        }
        if(intervals.length==j)
            return  intervals;
        int[][] chk=new int[j][];
        for(int i=0;i<j;i++)
        {
            chk[i]=intervals[i];
        }
        return  chk;
    }
}
