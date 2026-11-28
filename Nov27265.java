public class Nov27265 {
    public static void main(String[] args) {
        Nov27265 nov = new Nov27265();
        int[] nums = { 2, 4, 1, 1, 1, 1 };
        System.out.println("jump-->" + nov.jump(nums));
    }

    public int jump(int[] nums) {
        int n = nums.length - 1;
        int l = 0, r = 0, res = 0;
        while (r < n) {
            int farthest = 0;
            for (int i = l; i <= r; i++) {
                farthest = Math.max(nums[i] + i, farthest);
            }
            l = r + 1;
            r = farthest;
            res++;
        }
        return res;
    }

}
