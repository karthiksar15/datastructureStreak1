public class Dec2026 {
    public static void main(String[] args) {
        int[] prices = {1,3,4,0,4};
        Dec2026 dec=new Dec2026();
        System.out.println("maxProfit--->"+dec.maxProfit(prices));
    }
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int[][] dp=new int[n+1][2];
        for(int i=n-1;i>=0;i--)
        {
            for(int j=1;j>=0;j--)
            {
                if(j==1)
                {
                    int buy=dp[i+1][0]-prices[i];
                    int cold=dp[i+1][j];
                    dp[i][j]=Math.max(buy,cold);
                }else
                {
                    int sell=i+2<n?dp[i+2][1]+prices[i]:prices[i];
                    int cold=dp[i+1][j];
                    dp[i][j]=Math.max(sell,cold);
                }
            }
        }
        return dp[0][1];
    }
}
