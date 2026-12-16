class Solution {
    int[][] dp ;
    public int longestCommonSubsequence(String text1, String text2) {
        dp = new int[text1.length()][text2.length()];
        for(int i =0;i<text1.length();i++) 
        Arrays.fill(dp[i],-1);
        return helper(text1,text2,0,0);
    }

    public int helper(String t1 , String t2 , int i , int j) {
        if(i==t1.length() || j==t2.length())
        return 0;
        if(dp[i][j]!=-1);
        else 
        dp[i][j] = t1.charAt(i) == t2.charAt(j) ? 1 + helper(t1,t2,i+1,j+1) : Math.max(helper(t1,t2,i+1,j) , helper(t1,t2,i,j+1));
        return dp[i][j];
    }
}
