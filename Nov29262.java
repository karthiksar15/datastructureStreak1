public class Nov29262 {

    public static void main(String[] args) {
        int[] nums = { -2, 4, -5, 4, -5, 9, 4 };
        Nov29262 nov = new Nov29262();
        System.out.println("maxSubArr-->" + nov.maxSubarraySumCircular(nums));
    }

    public int maxSubarraySumCircular(int[] nums) {
        int globMax = nums[0], globMin = nums[0];
        int tot = 0;
        int max = 0, min = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            max = Math.max(max + nums[i], nums[i]);
            min = Math.min(min + nums[i], nums[i]);
            tot += nums[i];
            globMax = Math.max(globMax, max);
            globMin = Math.min(globMin, min);
        }
        return globMax > 0 ? Math.max(globMax, tot - globMin) : globMax;
    }

}
