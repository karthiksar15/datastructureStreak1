public class Dec13268 {

    public static void main(String[] args) {
        int[][] intervals = {{1,2},{2,4},{1,4}};
        Dec13268 dec=new Dec13268();
        System.out.println("erase-->"+dec.eraseOverlapIntervals(intervals));
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        int  prevEnd=intervals[0][1];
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
        return  res;
    }
}
