public class Nov28269 {

    public static void main(String[] args) {
        int[] nums = { 1, 2, 0, 1, 0 };
        Nov28269 nov = new Nov28269();
        System.out.println("canJump-->" + nov.canJump(nums));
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
