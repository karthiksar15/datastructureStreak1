public class Dec18264 {

    public static void main(String[] args) {
        int[] nums = {2,4,-3,5};
        Dec18264 dec=new Dec18264();
        System.out.println("maxPrdt-->"+dec.maxProduct(nums));
    }

    public int maxProduct(int[] nums) {
        int max=1,min=1;
        int res=nums[0];
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int tmp=max*nums[i];
            max=Math.max(Math.max(tmp,min*nums[i]),nums[i]);
            min=Math.min(Math.min(tmp,min*nums[i]),nums[i]);
            res=Math.max(res,max);
        }
        return res;
    }
}
