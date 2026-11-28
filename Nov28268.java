public class Nov28268 {

    public static void main(String[] args) {
        Nov28268 nov = new Nov28268();
        int[] arr = { 2, 4, 3, 2, 2, 5, 1, 4 };
        System.out.println("max-->" + nov.maxTurbulenceSize(arr));
    }

    public int maxTurbulenceSize(int[] arr) {
        int sign = -1;
        int n = arr.length;
        int res = 0, cnt = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                cnt = (sign == 0) ? cnt + 1 : 1;
                sign = 1;
            } else if (arr[i] < arr[i + 1]) {
                cnt = (sign == 1) ? cnt + 1 : 1;
                sign = 0;
            } else {
                cnt = 0;
                sign = -1;
            }
            res = Math.max(res, cnt);
        }
        return res + 1;
    }

}
