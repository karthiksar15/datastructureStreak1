public class Nov30265 {

    public static void main(String[] args) {
        String s = "ababd";
        Nov30265 nov = new Nov30265();
        System.out.println("longest--->" + nov.longestPalindrome(s));
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n + 1][n + 1];
        int idx = 0, len = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && j - i <= 2 || dp[i + 1][j + 1]) {
                    dp[i][j] = true;
                    if (j - i + 1 > len) {
                        len = j - i + 1;
                        idx = i;
                    }
                }
            }
        }
        return s.substring(idx, idx + len);
    }

}
