public class Dec20262 {
    public static void main(String[] args) {
        int[] nums = {2,2,2};
        int target = 2;
        Dec20262 dec=new Dec20262();
        System.out.println("findTarget-->"+dec.findTargetSumWays(nums,target));
    }
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        int n=nums.length;
        for(int i:nums)
        {
            sum+=i;
        }
        int subset=(target+sum)/2;
        int[][] dp=new int[n+1][subset+1];
        dp[0][0]=1;
        for(int i=1;i<=n;i++)
        {
            for(int j=0;j<=subset;j++)
            {
                dp[i][j]=dp[i-1][j];
                if(j>=nums[i-1])
                {
                    dp[i][j]+=dp[i-1][j-nums[i-1]];
                }
            }
        }
        return dp[n][subset];
    }
}
