class Solution {
    int[][] dp ;
    public int numDistinct(String s, String t) {
        dp= new int[s.length()][t.length()];
        for(int i =0;i<s.length();i++) 
        Arrays.fill(dp[i],-1);
        return helper(s,t,0,0);
    }
    public int helper(String s , String t , int i , int j) {
        if(j==t.length())
        return 1 ;
        if(i==s.length())
        return 0 ; 
        if(dp[i][j]!=-1);
        else {
            int match = 0;

            if(s.charAt(i) == t.charAt(j)) {
                match = Math.max(match , helper(s,t,i+1,j+1));
            }

            int skip = helper(s,t,i+1,j) ;

            dp[i][j] = match+skip ;
        }
        return dp[i][j];
        

    }
}
