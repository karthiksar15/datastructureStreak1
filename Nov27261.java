public class Nov27261 {

    public static void main(String[] args) {
        int[] nums = { 2, -3, 4, -2, 2, 1, -1, 4 };
        Nov27261 nov = new Nov27261();
        System.out.println("max-->" + nov.maxSubArray(nums));
    }

    public int maxSubArray(int[] nums) {
        int sum = nums[0], res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sum = Math.max(sum + nums[i], nums[i]);
            res = Math.max(res, sum);
        }
        return res;
    }

}
