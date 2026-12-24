public class Dec23263 {

    public static void main(String[] args) {
        int[] nums = { 3, 4, 4, 5, 6, 1, 2, 2 };
        int target = 1;
        Dec23263 dec = new Dec23263();
        System.out.println("search-->" + dec.search(nums, target));
    }

    public boolean search(int[] nums, int target) {
        int n = nums.length - 1;
        int l = 0, r = n;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target)
                return true;
            if (nums[l] < nums[mid]) {
                if (nums[l] <= target && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else if (nums[l] > nums[mid]) {
                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            } else {
                l++;
            }

        }
        return false;
    }

}
