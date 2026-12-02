import java.util.Arrays;

public class Nov30268 {

    public static void main(String[] args) {
        int[] coins = { 1, 5, 10 };
        int amount = 12;
        Nov30268 nov = new Nov30268();
        System.out.println("coins-->" + nov.coinChange(coins, amount));
    }

    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int j = 1; j < n; j++) {
                if (i >= coins[j - 1]) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coins[j - 1]]);
                }

            }
        }
        return dp[n];
    }

}
