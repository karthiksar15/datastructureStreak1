public class Nov30261 {

    public static void main(String[] args) {
        int[] cost = { 1, 2, 3 };
        Nov30261 nov = new Nov30261();
        System.out.println("minCost--->" + nov.minCostClimbingStairs(cost));
    }

    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.min(dp[i - 2] + cost[i - 2], dp[i - 1] + cost[i - 1]);
        }
        return dp[n];
    }

}
