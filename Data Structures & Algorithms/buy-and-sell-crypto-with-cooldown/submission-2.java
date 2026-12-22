class Solution {
    int[][] dp ;
    public int maxProfit(int[] prices) {
        dp = new int[prices.length+1][2];
        // for(int i =0;i<prices.length;i++)
        // Arrays.fill(dp[i],-1);
        // return helper(prices,0,true);
        int n = prices.length;

        for(int i = n-1 ; i >= 0 ; i--) {
            for(int j = 0; j<=1 ;j++) {
                if(j==1) {
                    dp[i][j] = Math.max(dp[i+1][0] - prices[i] , dp[i+1][1]);
                }
                else{
                    if(i+2>n)
                    dp[i][j] = Math.max(0 + prices[i] , dp[i+1][0]);
                    else 
                    dp[i][j] = Math.max(dp[i+2][1] + prices[i] , dp[i+1][0]);
                }
            }
        }
        return dp[0][1];
    }

    public int helper(int[] p , int i , boolean buying) {
        if(i>=p.length) 
        return 0;

        if(dp[i][buying == true ? 1 : 0]!=-1)
        return  dp[i][buying == true ? 1 : 0];

        if(buying) {
            return dp[i][buying == true ? 1 : 0] = Math.max(helper(p,i+1,false) - p[i] , helper(p,i+1,true));
        }
        else {
            return dp[i][buying == true ? 1 : 0] = Math.max(helper(p,i+2,true) + p[i] , helper(p,i+1,false));
        }
    }
}
