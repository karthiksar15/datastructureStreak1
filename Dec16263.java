public class Dec16263 {

    public static void main(String[] args) {
        int[] arr = {2,4,3,2,2,5,1,4};
        Dec16263 dec=new Dec16263();
        System.out.println("max-->"+dec.maxTurbulenceSize(arr));
    }

    public int maxTurbulenceSize(int[] arr) {
        int sign=-1,res=0,size=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<arr[i-1])
            {
                res=sign==0?res+1:1;
                sign=1;
            }else if(arr[i]>arr[i-1])
            {
                res=sign==1?res+1:1;
                sign=0;
            }else
            {
                sign=-1;
                res=0;
            }
            size=Math.max(res,size);
        }
        return size+1;
    }
}
