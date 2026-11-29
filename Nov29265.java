public class Nov29265 {

    public static void main(String[] args) {
        int[] nums = { 2, 4, 1, 1, 1, 1 };
        Nov29265 nov = new Nov29265();
        System.out.println("jump-->" + nov.jump(nums));
    }

    public int jump(int[] nums) {
        int tot = 0, l = 0, r = 0;
        int n = nums.length;
        while (r < n - 1) {
            int farthest = 0;
            for (int i = l; i <= r; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            tot++;
            l = r + 1;
            r = farthest;
        }
        return tot;
    }

}
