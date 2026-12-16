class Solution {
    int[][] dp ;
    public int longestCommonSubsequence(String text1, String text2) {
        dp = new int[text1.length()+1][text2.length()+1];
        // for(int i =0;i<text1.length();i++) 
        // Arrays.fill(dp[i],-1);
        // return helper(text1,text2,0,0);

        for(int i =text1.length()-1;i>=0;i--) {
            for(int j = text2.length()-1 ;j>=0;j--) {
                if(text1.charAt(i)==text2.charAt(j)) {
                    dp[i][j] = 1 + dp[i+1][j+1];
                }
                else {
                    dp[i][j] = Math.max(dp[i+1][j],dp[i][j+1]);
                }
            }
        }
        return dp[0][0];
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
