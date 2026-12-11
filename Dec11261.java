import java.util.HashSet;
import java.util.Set;

public class Dec11261 {
    public static void main(String[] args) {
        int[][] triplets = {{1,2,3},{7,1,1}};
        int[] target = {7,2,3};
        Dec11261 dec=new Dec11261();
        System.out.println("mergeTriplets-->"+dec.mergeTriplets(triplets,target));
    }

    public boolean mergeTriplets(int[][] triplets, int[] target)
    {
        Set<Integer> set=new HashSet<>();
        for(int[] t:triplets)
        {
            if(t[0]>target[0] || t[1]>target[1] || t[2]> target[2])
                return false;
            for(int i=0;i<t.length;i++)
            {
                if(t[i]==target[i])
                {
                    set.add(t[i]);
                }
            }
        }
        return set.size()==target.length;
    }
}
