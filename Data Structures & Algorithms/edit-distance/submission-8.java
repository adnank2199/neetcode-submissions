class Solution { 
    int[][] dp ;
    public int minDistance(String w1, String w2) {
        dp = new int[w1.length()+1][w2.length()+1];
        // for(int i =0;i<w1.length()+1;i++) 
        // Arrays.fill(dp[i],-1);
        // return helper(w1,w2,0,0);
        // dp[w1.length()][w2.length()] = 0;
        // for(int j=0;j<=w2.length();j++) 
        // dp[w1.length()][j] = w2.length()-j;

        for(int i=0;i<w1.length();i++) 
        dp[i][w2.length()] = w1.length()-i;

        int[] prev = new int[w2.length()+1];
        for(int j=0;j<w2.length();j++) 
        prev[j] = w2.length() - j;

        for(int i =w1.length()-1 ; i>=0 ; i--) {
            int[] curr = new int[w2.length()+1];
            curr[w2.length()] = w1.length()-i;
            for(int j=w2.length()-1 ; j>=0;j--) {
                if(w1.charAt(i) == w2.charAt(j))
                curr[j] = prev[j+1];
                else {
                    int insert = 1 + curr[j+1];
                    int delete = 1 + prev[j];
                    int replace = 1 + prev[j+1];

                    curr[j] = Math.min(insert,Math.min(delete,replace));
                }
            }
            prev=curr;
        }
        return prev[0];
    }

    public int helper(String w1 , String w2 , int i , int j) {
        if(dp[i][j]!=-1)
        return dp[i][j];
        if(i==w1.length()) {
            if(j==w2.length()) 
            return dp[i][j] = 0;
            else 
            return dp[i][j] = w2.length()-j;
        }
        if(j==w2.length()) {
            if(i==w1.length()) 
            return dp[i][j] = 0;
            else 
            return dp[i][j] = w1.length()-i;
        }
        
        
        if(w1.charAt(i) == w2.charAt(j)) {
            return dp[i][j] = helper(w1,w2,i+1,j+1);
        } 
        else {
            int insert = 1 + helper(w1,w2,i,j+1);
            int delete = 1 + helper(w1,w2,i+1,j);
            int replace = 1 + helper(w1,w2,i+1,j+1);

            return dp[i][j] = Math.min(insert,Math.min(delete,replace));
        }
    }
}
