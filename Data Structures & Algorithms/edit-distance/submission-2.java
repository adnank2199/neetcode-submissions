class Solution {
    int[][] dp ; 
    public int minDistance(String word1, String word2) {
        dp = new int[word1.length()+1][word2.length()+1]; 
        dp[word1.length()][word2.length()] = 0;
        for(int i=0 ;i<word2.length();i++) 
        dp[word1.length()][i]=word2.length()-i;
        for(int i=0;i<word1.length();i++) 
        dp[i][word2.length()]=word1.length()-i;
        for(int i =word1.length()-1 ; i>=0 ; i--) {
            for(int j=word2.length() -1 ; j>=0 ; j--) {
                if(word1.charAt(i)==word2.charAt(j)) {
                    dp[i][j] = dp[i+1][j+1];
                }
                else {
                    dp[i][j] = 1 + Math.min(dp[i][j+1],Math.min(dp[i+1][j],dp[i+1][j+1]));
                }
            }
        }
        return dp[0][0];
    }

    public int helper(String w1 , String w2 , int i , int j) {
        if(i==w1.length()) {
            if(j==w2.length()) 
            return 0;
            else 
            return w2.length()-j;
        }

        if(j==w2.length()) {
            if(i==w1.length()) 
            return 0;
            else 
            return w1.length()-i;
        }

        if(dp[i][j]!=-1)
        return dp[i][j];

        if(w1.charAt(i) == w2.charAt(j)) 
        return dp[i][j] = helper(w1,w2,i+1,j+1);
        else {
            return dp[i][j] = 1 + Math.min(helper(w1,w2,i,j+1) , Math.min(helper(w1,w2,i+1,j) , helper(w1,w2,i+1,j+1)));
        }
    }
}
