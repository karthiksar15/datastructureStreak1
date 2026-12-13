import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class Dec132612 {

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,3},{3,7},{6,6}};
        int[] queries = {2,3,1,7,6,8};
        Dec132612 dec=new Dec132612();
        System.out.println("minInterval--->"+Arrays.toString(dec.minInterval(intervals,queries)));
    }
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals,(a, b)->a[0]-b[0]);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        int n=queries.length;
        int[] res=new int[queries.length];
        for(int i=0;i<n;i++)
        {
            int j=0;
            while(j<intervals.length && intervals[j][0]<=queries[i])
            {
                pq.offer(new int[]{intervals[j][1]-intervals[j][0]+1,intervals[j][1]});
                j++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<queries[i])
                pq.poll();
            if(pq.isEmpty())
            {
                res[i]=-1;
            }else
            {
                res[i]=pq.peek()[0];
            }
            pq.clear();
        }
        return res;
    }
}
