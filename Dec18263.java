import java.util.Arrays;

public class Dec18263 {

    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,amount+1);
        dp[0]=0;
        for(int i=1;i<=n;i++)
        {
            for(int j=0;j<coins.length;j++)
            {
                if(i>=coins[j])
                {
                    dp[i]=Math.min(dp[i],1+dp[i-coins[j]]);
                }
            }
        }
        return dp[n]==amount+1?-1:dp[n];
    }

    public static void main(String[] args) {
        int[] coins = {1,5,10};
        int amount = 12;
        Dec18263 dec=new Dec18263();
        System.out.println("coinChange--->"+dec.coinChange(coins,amount));
    }
}
