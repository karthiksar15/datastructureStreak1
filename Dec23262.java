public class Dec23262 {

    public static void main(String[] args) {
        int[] nums = { 3, 4, 5, 6, 1, 2 };
        int target = 1;
        Dec23262 dec = new Dec23262();
        System.out.println("search-->" + dec.search(nums, target));
    }

    public int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target)
                return mid;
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
        return -1;
    }

}
