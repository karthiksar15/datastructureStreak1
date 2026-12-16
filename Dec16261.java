public class Dec16261 {

    public static void main(String[] args) {
        Dec16261 dec=new Dec16261();
        int[] nums = {2,-3,4,-2,2,1,-1,4};
        System.out.println("maxSubArray--->"+dec.maxSubArray(nums));
    }
    public int maxSubArray(int[] nums) {
        int max=nums[0],sum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            sum=Math.max(sum+nums[i],nums[i]);
            max=Math.max(max,sum);
        }
        return max;
    }
}
