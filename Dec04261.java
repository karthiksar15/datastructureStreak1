public class Dec04261 {

    public static void main(String[] args) {
        int[] nums = { 2, -3, 4, -2, 2, 1, -1, 4 };
        Dec04261 dec = new Dec04261();
        System.out.println("maxSubArray--->" + dec.maxSubArray(nums));
    }

    public int maxSubArray(int[] nums) {
        int sum = 0, max = 0;
        for (int n : nums) {
            sum = Math.max(sum + n, n);
            max = Math.max(max, sum);
        }
        return max;
    }

}
