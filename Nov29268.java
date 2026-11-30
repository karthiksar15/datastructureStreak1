import java.util.HashMap;
import java.util.Map;

public class Nov29268 {

    public static void main(String[] args) {
        int[] hand = { 1, 2, 4, 2, 3, 5, 3, 4 };
        int groupSize = 4;
        Nov29268 nov = new Nov29268();
        System.out.println("isNstraight-->" + nov.isNStraightHand(hand, groupSize));
    }

    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int h : hand) {
            map.put(h, map.getOrDefault(h, 0) + 1);
        }
        int n = hand.length;
        for (int i = 0; i < n; i++) {
            int start = hand[i];
            while (map.getOrDefault(start - 1, 0) > 0)
                start--;
            while (start <= hand[i]) {
                while (map.get(hand[i]) > 0) {
                    for (int j = start; j < Math.min(start + groupSize, n); j++) {
                        if (map.getOrDefault(j, 0) == 0)
                            return false;
                        map.put(j, map.get(j) - 1);
                    }
                }
                start++;
            }
        }
        return true;
    }

}
