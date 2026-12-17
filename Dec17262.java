import java.util.Arrays;

public class Dec17262 {

    public static void main(String[] args) {
        int[][] intervals = {{1,2},{2,4},{1,4}};
        Dec17262 dec=new Dec17262();
        System.out.println("erase--->"+dec.eraseOverlapIntervals(intervals));
    }
    public int eraseOverlapIntervals(int[][] intervals) {
        int cnt=0,prevEnd=0;
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        for(int[] interval:intervals)
        {
            if(interval[0]<prevEnd)
            {
                cnt++;
            }else {
                prevEnd = interval[1];
            }

        }
        return  cnt;
    }
}
