public class Dec2326 {

    public static void main(String[] args) {
        int[] nums = { 3, 4, 5, 6, 1, 2 };
        Dec2326 dec = new Dec2326();
        System.out.println("findMin-->" + dec.findMin(nums));
    }

    public int findMin(int[] nums) {
        int n = nums.length - 1;
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r) / 2;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return nums[l];
    }

}
