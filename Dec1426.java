public class Dec1426 {
    public static void main(String[] args) {
        Dec1426 dec=new Dec1426();
        System.out.println("climb Stairs--->"+dec.climbStairs(3));
    }

    public int climbStairs(int n) {
            if(n==1)
                return 1;
            if(n==2)
                return 2;
            int[] dp=new int[n+1];
            dp[1]=1;
            dp[2]=2;
            for(int i=3;i<=n;i++)
            {
                dp[i]=dp[i-2]+dp[i-1];
            }
        return dp[n];
    }
}
