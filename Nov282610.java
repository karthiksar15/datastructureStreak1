public class Nov282610 {

    public static void main(String[] args) {
        int[] nums = { 2, 4, 1, 1, 1, 1 };
        Nov282610 nov = new Nov282610();
        System.out.println("jump-->" + nov.jump(nums));
    }

    public int jump(int[] nums) {
        int res = 0;
        int l = 0, r = 0;
        while (r < nums.length - 1) {
            int farthest = 0;
            for (int j = l; j <= r; j++) {
                farthest = Math.max(farthest, j + nums[j]);
            }
            l = r + 1;
            r = farthest;
            res++;
        }
        return res;
    }

}
