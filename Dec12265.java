import java.util.Arrays;
import java.util.PriorityQueue;

public class Dec12265 {

    public static void main(String[] args) {
        int n = 2;
        int[][] meetings = {{1,20},{2,10},{3,5},{6,8},{4,9}};
        Dec12265 dec=new Dec12265();
        System.out.println("mostBooked-->"+dec.mostBooked(n,meetings));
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
                int[] queue= pq.poll();
                pq.offer(new int[]{start,queue[1]});
            }
            int[] room=pq.poll();
            int tot=room[0]+(end-start);
            pq.offer(new int[]{tot,room[1]});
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
        return  maxRoom;
    }
}
