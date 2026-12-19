public class Dec1826 {

    public static void main(String[] args) {
        String s = "abcd";
        Dec1826 dec=new Dec1826();
        System.out.println("longest--->"+dec.longestPalindrome(s));
    }
    public String longestPalindrome(String s) {
        int n=s.length();
        boolean[][] dp=new boolean[n][n];
        int longest=0,index=0;
        //dp[n][n-1]=true;
        for(int i=n-1;i>=0;i--)
        {
            for(int j=i;j<n;j++)
            {
                if(s.charAt(i)==s.charAt(j) && (j-i+1<=2 || dp[i+1][j-1]))
                {
                    dp[i][j]=true;
                    if(longest<(j-i+1))
                    {
                        longest=j-i+1;
                        index=i;
                    }
                }
            }
        }
        return s.substring(index,index+longest);
    }
}
