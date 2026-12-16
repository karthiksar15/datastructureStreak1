public class Dec16264 {

    public static void main(String[] args) {
        int[] nums = {1,2,0,1,0};
        Dec16264 dec=new Dec16264();
        System.out.println("canJump-->"+dec.canJump(nums));
    }

    public boolean canJump(int[] nums) {
        int target=nums.length-1;
        for(int i=nums.length-1;i>=0;i--)
        {
            if(i+nums[i]>=target)
            {
                target=i;
            }
        }
        return target==0;
    }
}
