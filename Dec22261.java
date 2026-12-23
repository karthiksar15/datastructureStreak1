public class Dec22261 {

    public static void main(String[] args) {
        int[] weights = { 2, 4, 6, 1, 3, 10 };
        int days = 4;
        Dec22261 dec = new Dec22261();
        System.out.println("shipwithindays--->" + dec.shipWithinDays(weights, days));
    }

    public int shipWithinDays(int[] weights, int days) {
        int l = 0, r = 0;
        for (int w : weights) {
            l = Math.max(l, w);
            r += w;
        }
        int res = r;
        while (l <= r) {
            int cap = (l + r) / 2;
            if (canShip(weights, days, cap)) {
                res = Math.min(res, cap);
                r = cap - 1;
            } else {
                l = cap + 1;
            }
        }
        return res;
    }

    public boolean canShip(int[] weights, int days, int cap) {
        int tot = 0, freq = 1;
        for (int w : weights) {
            tot += w;
            if (tot > cap) {
                freq++;
                if (freq > days) {
                    return false;
                }
                tot = w;
            }
        }
        return true;
    }

}
