class Solution {
    int[][] dp;
    public boolean isMatch(String s, String p) {
        dp = new int[s.length()+1][p.length()+1];
        for(int i =0 ;i < s.length()+1 ; i ++) {
            Arrays.fill(dp[i],-1);
        }
        return helper(s,p,0,0)==1;
    }

    public int helper(String s, String p , int i ,int j) {
        if(i>=s.length() && j>=p.length()) 
        return 1;

        if(j>=p.length()) 
        return 0;

        if(dp[i][j] != -1)
        return dp[i][j];

        if(s.length() > i && p.charAt(j) == s.charAt(i)) {
            if(p.length() > j+1 && p.charAt(j+1) == '*') {
                return dp[i][j] = helper(s,p,i+1,j) + helper(s,p,i,j+2) > 0 ? 1  : 0;
            }
            else {
                return dp[i][j] = helper(s,p,i+1,j+1);
            }
        }
        else if(p.charAt(j) == '.') {
            if(j+1 < p.length() && p.charAt(j+1) == '*') {
                return dp[i][j] =(helper(s,p,i,j+2) == 1 ||(i < s.length() && helper(s,p,i+1,j) == 1)) ? 1 : 0;
            }
            else {
                return dp[i][j] =(i < s.length() && helper(s,p,i+1,j+1) == 1) ? 1 : 0;
            }
        }
        else {
            if(p.length() > j+1 && p.charAt(j+1) == '*') {
                return dp[i][j] = helper(s,p,i,j+2);
            }
            else {
                return dp[i][j] = 0;
            }
        }
    } 
}
