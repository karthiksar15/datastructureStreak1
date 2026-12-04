public class Dec04265 {

    public static void main(String[] args) {
        int[] nums = { 2, 4, 1, 1, 1, 1 };
        Dec04265 dec = new Dec04265();
        System.out.println("jump-->" + dec.jump(nums));
    }

    public int jump(int[] nums) {
        int n = nums.length;
        int l = 0, r = 0, res = 0;
        while (r < n - 1) {
            int farthest = 0;
            for (int i = l; i <= r; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            l = r + 1;
            r = farthest;
            res++;
        }
        return res;
    }

}
