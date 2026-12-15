class Solution {
    int[][] dp ; 
    public int change(int amount, int[] coins) {
        dp = new int[coins.length+1][amount+1];
        // for(int i=0;i<coins.length;i++) 
        // Arrays.fill(dp[i],-1);
        // return helper(coins,amount,0);

        for(int i = coins.length-1;i>=0;i--) {
            dp[i][0] = 1;
            for(int j =1; j<amount+1 ; j++) {
                int take = (j-coins[i]) < 0 ? 0 : dp[i][j-coins[i]];
                int skip = dp[i+1][j];

                dp[i][j] = take + skip;
            }
        }

        return dp[0][amount];

    }
    public int helper(int[] coins , int amount , int i) {
        if(i== coins.length || amount < 0) 
        return 0;
        if(amount==0)
        return 1;
        if(dp[i][amount] != -1);
        else
        dp[i][amount] =  helper(coins,amount-coins[i] , i) + helper(coins,amount,i+1);
        return dp[i][amount];
    }
}
