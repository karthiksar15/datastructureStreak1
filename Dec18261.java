public class Dec18261 {

    public static void main(String[] args) {
    String s="abc";
    Dec18261 dec=new Dec18261();
    System.out.println("count--->"+dec.countSubstrings(s));
    }
    public int countSubstrings(String s) {
        int n=s.length();
        boolean[][] dp=new boolean[n][n];
        int count=0;
        for(int i=n-1;i>=0;i--)
        {
            for(int j=i;j<n;j++)
            {
                if(s.charAt(i)==s.charAt(j) && (j-i+1<=2 ||dp[i+1][j-1]))
                {
                    dp[i][j]=true;
                    count++;
                }
            }
        }
        return count;
    }
}
