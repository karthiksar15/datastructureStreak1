public class Nov27263 {

    public static void main(String[] args) {
        int[] arr = { 2, 4, 3, 2, 2, 5, 1, 4 };
        Nov27263 nov = new Nov27263();
        System.out.println("max-->" + nov.maxTurbulenceSize(arr));
    }

    public int maxTurbulenceSize(int[] arr) {
        int sign = -1, longest = 0, res = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                longest = (sign == 0) ? longest + 1 : 1;
                sign = 1;
            } else if (arr[i] < arr[i + 1]) {
                longest = (sign == 1) ? longest + 1 : 1;
                sign = 0;
            } else {
                longest = 0;
                sign = -1;
            }
            res = Math.max(longest, res);
        }
        return res + 1;
    }

}
