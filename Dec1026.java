import java.util.Arrays;

public class Dec1026 {


    public static void main(String[] args) {
        int[] ratings = {4,3,5};
        Dec1026 dec=new Dec1026();
        System.out.println("candy-->"+dec.candy(ratings));
    }

    public int candy(int[] ratings) {
        int n=ratings.length;
        int[] arr=new int[n];
        Arrays.fill(arr,1);
        for(int i=1;i<n;i++)
        {
            if(ratings[i]>ratings[i-1])
                arr[i]=arr[i-1]+1;
        }
        for(int i=n-2;i>=0;i--)
        {
            if(ratings[i]>ratings[i+1])
                arr[i]=arr[i+1]+1;
        }
        int sum=0;
        for(int a:arr)
            sum+=a;
        return sum;
    }

}
