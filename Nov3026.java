public class Nov3026 {

    public static void main(String[] args) {
        Nov3026 nov = new Nov3026();
        System.out.println("climb stairs-->" + nov.climbStairs(3));
    }

    public int climbStairs(int n) {
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 2] + dp[i - 1];
        }
        return dp[n];
    }

}
