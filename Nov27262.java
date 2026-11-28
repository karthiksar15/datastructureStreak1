public class Nov27262 {

    public static void main(String[] args) {
        int[] nums = { -2, 4, -5, 4, -5, 9, 4 };
        Nov27262 nov = new Nov27262();
        System.out.println("max-->" + nov.maxSubarraySumCircular(nums));
    }

    public int maxSubarraySumCircular(int[] nums) {
        int sum = 0, res = 0, total = 0;
        int glbSum = nums[0], glbRes = nums[0];
        for (int i = 0; i < nums.length; i++) {
            sum = Math.max(nums[i] + sum, nums[i]);
            res = Math.min(nums[i] + res, nums[i]);
            total += nums[i];
            glbSum = Math.max(glbSum, sum);
            glbRes = Math.min(glbRes, res);
        }
        return glbSum > 0 ? Math.max(glbSum, total - glbRes) : glbSum;
    }

}
