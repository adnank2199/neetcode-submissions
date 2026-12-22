class Solution {
    int[][] dp ;
    public int maxProfit(int[] prices) {
        dp = new int[prices.length][2];
        for(int i =0;i<prices.length;i++)
        Arrays.fill(dp[i],-1);
        return helper(prices,0,true);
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
