public class Nov29263 {

    public static void main(String[] args) {
        int[] arr = { 2, 4, 3, 2, 2, 5, 1, 4 };
        Nov29263 nov = new Nov29263();
        System.out.println("maxtubro-->" + nov.maxTurbulenceSize(arr));
    }

    public int maxTurbulenceSize(int[] arr) {
        int sign = -1;
        int tot = 0;
        int res = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                if (sign == 0) {
                    tot++;
                } else {
                    tot = 1;
                }

                sign = 1;
            } else if (arr[i] < arr[i + 1]) {
                if (sign == 1) {
                    tot++;
                } else {
                    tot = 1;
                }
                sign = 0;
            } else {
                sign = -1;
                tot = 0;
            }
            res = Math.max(res, tot);
        }
        return res + 1;
    }

}
