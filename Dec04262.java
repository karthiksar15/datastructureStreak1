public class Dec04262 {

    public static void main(String[] args) {
        int[] nums = { -2, 4, -5, 4, -5, 9, 4 };
        Dec04262 dec = new Dec04262();
        System.out.println("maxSubArrays-->" + dec.maxSubarraySumCircular(nums));
    }

    public int maxSubarraySumCircular(int[] nums) {
        int globMax = nums[0], globMin = nums[0];
        int max = 0, min = 0, tot = 0;
        for (int i : nums) {
            max = Math.max(i + max, i);
            min = Math.min(i + min, i);
            tot += i;
            globMax = Math.max(max, globMax);
            globMin = Math.min(min, globMin);
        }
        return globMax > 0 ? Math.max(globMax, tot - globMin) : globMax;
    }

}
