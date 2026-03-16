public class LongestPalindromicSubsequence {
    //https:https://leetcode.com/problems/longest-palindromic-subsequence/
    public int longestPalindromicSubsequence(String s, String r) {
       int n = s.length() , m = r.length();
       int[][] dp = new int[n+1][m+1];
       for(int i=1;i<=n;i++){
        for(int j =1;j<=m;j++){
            if(s.charAt(i-1) == r.charAt(j-1))
               dp[i][j] = 1+dp[i-1][j-1];
            else
               dp[i][j] = Math.max(dp[i-1][j] , dp[i][j-1]);            
        }
       } 
       return dp[n][m];
    }
    public static void main(String[] args) {
        LongestPalindromicSubsequence lcs = new LongestPalindromicSubsequence();
        String r = "adaraa" , s = "aarada";
        System.out.println(lcs.longestPalindromicSubsequence(s, r));
    }
}
