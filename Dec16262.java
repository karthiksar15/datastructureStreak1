public class Dec16262 {

    public static void main(String[] args) {
        int[] nums = {-2,4,-5,4,-5,9,4};
        Dec16262 dec=new Dec16262();
        System.out.println("maxSubarray--->"+dec.maxSubarraySumCircular(nums));
    }
    public int maxSubarraySumCircular(int[] nums) {
        int glbMax=nums[0],glbMin=nums[0];
        int max=nums[0],min=nums[0],tot=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            max=Math.max(max+nums[i],nums[i]);
            min=Math.min(min+nums[i],nums[i]);
            tot+=nums[i];
            glbMax=Math.max(glbMax,max);
            glbMin=Math.min(glbMin,min);
        }
        return glbMax>0?Math.max(glbMax,tot-glbMin):glbMax;
    }
}
