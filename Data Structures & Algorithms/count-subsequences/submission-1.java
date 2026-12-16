class Solution {
    int[][] dp ;
    public int numDistinct(String s, String t) {
        dp= new int[s.length()+1][t.length()+1];
        
        // return helper(s,t,0,0);
        dp[s.length()][t.length()] = 1 ;
        int[] prev = new int[t.length()+1] ; 
        prev[t.length()] = 1; 

        for(int i=s.length()-1 ; i>=0;i--) {
            int[] curr = new int[t.length()+1];
            curr[t.length()]=1;
            for(int j = 0 ; j<t.length();j++) {
                int match = (s.charAt(i) == t.charAt(j)) ? prev[j+1] : 0 ;
                int skip = prev[j]; 
                curr[j] = match+skip;
            }
            prev=curr;
        }
        return prev[0];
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
