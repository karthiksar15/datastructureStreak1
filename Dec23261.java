public class Dec23261 {

    public static void main(String[] args) {
        int[] nums = { 3, 4, 5, 6, 1, 2 };
        int target = 1;
        Dec23261 dec = new Dec23261();
        System.out.println("Search-->" + dec.search(nums, target));
    }

    public int search(int[] nums, int target) {
        int n = nums.length - 1;
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r) / 2;
            if (nums[mid] >= nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        int pivot = l - 1;
        int left = 0;
        int right = n;
        if (target >= nums[0] && target <= nums[pivot]) {
            right = pivot;
        } else {
            left = l;
        }
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return -1;
    }

}
