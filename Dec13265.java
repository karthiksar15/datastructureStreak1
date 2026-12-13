import java.util.Arrays;

public class Dec13265 {

    public static void main(String[] args) {
        int[][] intervals = {{1,2},{2,4},{1,4}};
        Dec13265 dec=new Dec13265();
        System.out.println("erase--->"+dec.eraseOverlapIntervals(intervals));
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        int prevEnd=intervals[0][1];
        int res=0;
        for(int i=1;i<intervals.length;i++)
        {
            if(intervals[i][0]<prevEnd)
            {
                res++;
            }else
            {
                prevEnd=intervals[i][1];
            }
        }
        return res;
    }
}
