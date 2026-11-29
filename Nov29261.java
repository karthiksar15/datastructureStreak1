public class Nov29261 {

    public static void main(String[] args) {
        Nov29261 nov = new Nov29261();
        int[] nums = { 2, -3, 4, -2, 2, 1, -1, 4 };
        System.out.println("maxSubArrays-->" + nov.maxSubArray(nums));
    }

    public int maxSubArray(int[] nums) {
        int sum = 0, max = nums[0];
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            sum = Math.max(sum + nums[i], nums[i]);
            max = Math.max(max, sum);
        }
        return max;
    }

}
