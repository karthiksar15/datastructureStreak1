public class Dec04264 {

    public static void main(String[] args) {
        int[] nums = { 1, 2, 0, 1, 0 };
        Dec04264 dec = new Dec04264();
        System.out.println("canJump-->" + dec.canJump(nums));
    }

    public boolean canJump(int[] nums) {
        int n = nums.length;
        int target = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + nums[i] >= target) {
                target = i;
            }
        }
        return target == 0;
    }

}
