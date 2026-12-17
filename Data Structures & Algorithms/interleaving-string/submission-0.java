class b00l { 
    boolean res ;
}
class Solution {
    int[][][] dp ;
    public boolean isInterleave(String s1, String s2, String s3) {
        dp = new int[s1.length()+1][s2.length()+1][s3.length()+1];
        for(int i=0;i<s1.length()+1;i++)
        for(int j=0;j<s2.length()+1;j++)
        Arrays.fill(dp[i][j] , -1);
        return helper(s1,s2,s3,0,0,0);
    }
    public boolean helper(String s1 , String s2 , String s3 , int i , int j , int k) {
        if(i==s1.length() && j==s2.length()) {
            if(k==s3.length())
            return true;
            else 
            return false;
        }
        if(k==s3.length())
        return false;
        

        if(dp[i][j][k] != -1);
        else{
            if(i!=s1.length() && s3.charAt(k) == s1.charAt(i) && j!=s2.length() && s3.charAt(k) == s2.charAt(j))
            dp[i][j][k] = helper(s1,s2,s3,i+1,j,k+1) || helper(s1,s2,s3,i,j+1,k+1) ? 1 : 0 ;
            else if(i!=s1.length() && s3.charAt(k) == s1.charAt(i))
            dp[i][j][k] = helper(s1,s2,s3,i+1,j,k+1) ? 1 : 0 ;
            else if(j!=s2.length() && s3.charAt(k) == s2.charAt(j))
            dp[i][j][k] = helper(s1,s2,s3,i,j+1,k+1) ? 1 : 0 ;
            else 
            dp[i][j][k] = 0;
        }  
        
        return dp[i][j][k]==1 ? true : false ;
    }
}
