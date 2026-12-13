class Solution {
    int[][] dp ;
    public int coinChange(int[] coins, int amount) {
        dp = new int[coins.length+1][amount+1];
        for(int i=0;i<amount+1;i++) {
            dp[coins.length][i]=-1;
        }

        for(int i=coins.length-1;i>=0;i--) {
            for(int j=0 ; j<amount+1;j++) {
                if(j==0)
                {dp[i][j] = 0; continue;}

                int take = (j-coins[i] < 0) || dp[i][j-coins[i]] < 0 ? Integer.MAX_VALUE : 1 + dp[i][j-coins[i]];
                int skip = (dp[i+1][j] < 0) ? Integer.MAX_VALUE : dp[i+1][j];

                dp[i][j] = Math.min(take,skip) == Integer.MAX_VALUE ? -1 : Math.min(take,skip);

            }
        }

        return dp[0][amount];

        // return helper(coins,0,amount) == Integer.MAX_VALUE ? -1 : helper(coins,0,amount);
    }

    public int helper(int[] coins , int i , int a) {
        if(a==0)
        return 0 ;
        if(i==coins.length || a<0)
        return -1;
        if(dp[i][a]!=-1);
        else {
        int take = helper(coins , i , a-coins[i]);
        take = take < 0 || take == Integer.MAX_VALUE  ? Integer.MAX_VALUE : 1 + take ;

        int skip = helper(coins,i+1,a);
        skip = skip < 0 ? Integer.MAX_VALUE : skip ;
        dp[i][a]=Math.min(take,skip);
        }
        
        return dp[i][a];
    }
}
