class Solution {
    int[][] dp;
    public int longestPalindromeSubseq(String s) {
        dp = new int[s.length()][s.length()];
        // for(int i=0;i<s.length();i++) 
        // Arrays.fill(dp[i] , -1);
        // return helper(s,0,s.length()-1);
        // for(int i =0;i<s.length();i++)
        // for(int j=0;j<s.length();j++) {
        //     if(i==j)
        //     dp[i][j]=1;
        //     if(i>j)
        //     dp[i][j]=0;
        // }

        int[] prev = new int[s.length()];

        for(int i =s.length()-1 ;i>=0;i--) {
            int[] curr = new int[s.length()];
            curr[i]= 1 ;
            for(int j = i+1 ;j<s.length();j++) {
                if(s.charAt(i)==s.charAt(j)) {
                    curr[j] = 2 + prev[j-1];
                }
                else {
                    curr[j] = Math.max(prev[j] , curr[j-1]);
                }
            }
            prev = curr ; 
        }
        return prev[s.length()-1];

    }
    
    public int helper(String s , int L , int R) {
        if(L==R)
        return 1 ;
        if(L>R) {
            return 0;
        }
        if(dp[L][R]!=-1)
        return dp[L][R];

        if(s.charAt(L) == s.charAt(R)) {
            return dp[L][R] = 2 + helper(s,L+1,R-1);
        }
        else {
            return dp[L][R] = Math.max(helper(s,L+1,R) , helper(s,L,R-1));
        }
    }
}