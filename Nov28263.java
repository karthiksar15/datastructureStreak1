import java.util.HashMap;
import java.util.Map;

public class Nov28263 {

    public static void main(String[] args) {
        Nov28263 nov = new Nov28263();
        int[] hand = { 1, 2, 4, 2, 3, 5, 3, 4 };
        int groupSize = 4;
        System.out.println("isNStraight-->" + nov.isNStraightHand(hand, groupSize));
    }

    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int h : hand) {
            map.put(h, map.getOrDefault(h, 0) + 1);
        }
        for (int h : hand) {
            int start = h;
            while (map.getOrDefault(h - 1, 0) > 0)
                start--;
            while (start <= h) {
                while (map.getOrDefault(start, 0) > 0) {
                    for (int i = start; i < start + groupSize; i++) {
                        if (map.getOrDefault(i, 0) == 0)
                            return false;
                        map.put(i, map.get(i) - 1);
                    }
                }
                start++;
            }
        }
        return true;
    }

}
