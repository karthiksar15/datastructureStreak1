public class Nov28266 {

    public static void main(String[] args) {
        int[] nums = { 2, -3, 4, -2, 2, 1, -1, 4 };
        Nov28266 nov = new Nov28266();
        System.out.println("maxSubArray-->" + nov.maxSubArray(nums));
    }

    public int maxSubArray(int[] nums) {
        int max = nums[0], sum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sum = Math.max(sum + nums[i], nums[i]);
            max = Math.max(sum, max);
        }
        return max;
    }

}
