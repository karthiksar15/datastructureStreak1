public class Dec2426 {

    public static void main(String[] args) {
        Dec2426 dec = new Dec2426();
        int[] nums1 = { 1, 3 };
        int[] nums2 = { 2, 4 };
        System.out.println("findMedian--->" + dec.findMedianSortedArrays(nums1, nums2));
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] m = nums1;
        int[] n = nums2;
        int total = m.length + n.length;
        int half = (total + 1) / 2;
        if (n.length < m.length) {
            int[] temp = m;
            m = n;
            n = temp;
        }
        int l = 0;
        int r = m.length;
        while (l <= r) {
            int i = (l + r) / 2;
            int j = half - i;
            int aleft = i > 0 ? m[i - 1] : Integer.MIN_VALUE;
            int aright = i < m.length ? m[i] : Integer.MAX_VALUE;
            int bleft = j > 0 ? n[j - 1] : Integer.MIN_VALUE;
            int bright = j < n.length ? n[j] : Integer.MAX_VALUE;

            if (aleft <= bright && bleft <= aright) {
                if (total % 2 != 0)
                    return Math.max(aleft, bleft);
                return (Math.max(aleft, bleft) + Math.min(aright, bright)) / 2.0;
            } else if (aleft > bright) {
                r = i - 1;
            } else {
                l = i + 1;
            }
        }
        return -1;
    }

}
