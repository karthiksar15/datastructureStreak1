import java.util.Arrays;
import java.util.PriorityQueue;

public class Dec132611 {
    public static void main(String[] args) {
        Dec132611 dec=new Dec132611();
        int n = 2;
        int[][] meetings = {{1,10},{2,10},{3,10},{4,10}};
        System.out.println("most--->"+dec.mostBooked(n,meetings));
    }
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings,(a,b)->a[0]-b[0]);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]==b[0]?a[1]-b[1]:a[0]-b[0]);
        for(int i=0;i<n;i++)
        {
            pq.offer(new int[]{0,i});
        }
        int[] count=new int[n];
        for(int i=0;i<meetings.length;i++)
        {
            int start=meetings[i][0];
            int end=meetings[i][1];
                while(!pq.isEmpty() && pq.peek()[0]<start)
                {
                    int[] p=pq.poll();
                    pq.offer(new int[]{start,p[1]});
                }
                int[] room=pq.poll();
                pq.offer(new int[]{room[0]+end-start+1,room[1]});
                count[room[1]]++;
        }
        int maxRoom=0;
        for(int i=1;i<n;i++)
        {
            if(count[i]>count[maxRoom])
            {
                maxRoom=i;
            }
        }
        return maxRoom;
    }
}
