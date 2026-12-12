import java.util.Arrays;

public class Dec12262 {

    public static void main(String[] args) {
        int[][] intervals = {{1,2},{2,4},{1,4}};
        Dec12262 dec=new Dec12262();
        System.out.println("overlap--->"+dec.eraseOverlapIntervals(intervals));
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int res=0;
        int prevEnd=intervals[0][1];
        for(int i=1;i<intervals.length;i++)
        {
            int start=intervals[i][0];
            int end=intervals[i][1];
            if(start<prevEnd)
            {
                res++;
            }else
            {
                prevEnd=end;
            }
        }
    return  res;
    }
}
