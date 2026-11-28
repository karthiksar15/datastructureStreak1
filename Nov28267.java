public class Nov28267 {

    public static void main(String[] args) {
        int[] nums = { -2, 4, -5, 4, -5, 9, 4 };
        Nov28267 nov = new Nov28267();
        System.out.println("max-->" + nov.maxSubarraySumCircular(nums));
    }

    public int maxSubarraySumCircular(int[] nums) {
        int globMax = nums[0], globMin = nums[0];
        int max = 0, min = 0, tot = 0;
        for (int n : nums) {
            max = Math.max(max + n, n);
            min = Math.min(min + n, n);
            tot += n;
            globMax = Math.max(globMax, max);
            globMin = Math.min(globMin, min);
        }
        return globMax > 0 ? Math.max(globMax, tot - globMin) : globMax;
    }

}
