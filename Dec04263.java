public class Dec04263 {

    public static void main(String[] args) {
        int[] arr = { 2, 4, 3, 2, 2, 5, 1, 4 };
        Dec04263 dec = new Dec04263();
        System.out.println("maxTurb-->" + dec.maxTurbulenceSize(arr));
    }

    public int maxTurbulenceSize(int[] arr) {
        int sign = -1, tot = 0, res = 0;
        ;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                if (sign == 0)
                    tot++;
                else
                    tot = 1;
                sign = 1;
            } else if (arr[i] > arr[i + 1]) {
                if (sign == 1)
                    tot++;
                else
                    tot = 1;
                sign = 0;
            } else {
                tot = 0;
                sign = -1;
            }
            res = Math.max(res, tot);
        }
        return res + 1;
    }

}
