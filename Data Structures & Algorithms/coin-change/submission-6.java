class Solution {
    int[][] dp ;
    public int coinChange(int[] coins, int amount) {
        dp = new int[coins.length][amount+1];
        for(int i =0;i<coins.length;i++)
        Arrays.fill(dp[i],-1);
        return helper(coins,0,amount) == Integer.MAX_VALUE ? -1 : helper(coins,0,amount);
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
