import java.util.Arrays;

public class Dec21261 {

    public static void main(String[] args) {
        Dec21261 dec = new Dec21261();
        int[] piles = { 1, 4, 3, 2 };
        int h = 9;
        System.out.println("minEating-->" + dec.minEatingSpeed(piles, h));
    }

    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = 0;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            long tot = 0;
            for (int p : piles) {
                tot += Math.ceil((double) p / mid);
            }
            if (tot <= h) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return res;
    }

}
