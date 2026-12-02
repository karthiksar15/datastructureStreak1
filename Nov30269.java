public class Nov30269 {

    public static void main(String[] args) {
        int[] nums = { 2, 4, -3, 5 };
        Nov30269 nov = new Nov30269();
        System.out.println("maxPrdt--->" + nov.maxProduct(nums));
    }

    public int maxProduct(int[] nums) {
        int maxPrdt = 1, minPrdt = 1, res = nums[0];
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int temp = maxPrdt * nums[i];
            maxPrdt = Math.max(Math.max(temp, nums[i] * minPrdt), nums[i]);
            minPrdt = Math.min(Math.min(temp, nums[i] * minPrdt), nums[i]);
            res = Math.max(res, maxPrdt);
        }
        return res;
    }

}
