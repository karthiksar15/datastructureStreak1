import java.util.HashMap;
import java.util.Map;

public class Dec11263 {

    public static void main(String[] args) {
        int[] hand = {1,2,4,2,3,5,3,4};
        int groupSize = 4;
        Dec11263 dec=new Dec11263();
        System.out.println("isStraight--->"+dec.isNStraightHand(hand,groupSize));
    }

    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int num:hand)
        {
            mp.put(num,mp.getOrDefault(num,0)+1);
        }
        for(int num:hand)
        {
            int start=num;
            while(mp.getOrDefault(start-1,0)>0)
                start--;
            while(start<=num) {
                while (mp.getOrDefault(start, 0) > 0) {
                    for (int i = start; i < start + groupSize; i++) {
                        if (mp.getOrDefault(i, 0) == 0)
                            return false;
                        mp.put(i, mp.get(i) - 1);
                    }
                }
                start++;
            }
        }
        return true;
    }
}
