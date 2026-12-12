class Solution {
    List<Integer> p ; 
    List<Integer> w ; 
    int[][] dp ;
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        p=profit;
        w=weight;
        dp = new int[p.size()+1][capacity+1];

        for(int i =p.size()-1;i>=0;i--) {
            for(int j = 0 ; j<capacity+1 ;j++) {
                int take = (j-w.get(i)) < 0 ? 0 : p.get(i) + dp[i][j-w.get(i)];
                int skip = dp[i+1][j];
                dp[i][j] = Math.max(take,skip);
            }
        }

        return dp[0][capacity];

    }

    // public int helper(int i , int c) {
    // //     if(i==p.size())
    // //     return 0;
    // //     if(dp[i][c]!=-1);
    // //     else 
    // //     dp[i][c] = Math.max(helper(i+1,c) , (c-w.get(i)) < 0 ? 0 : p.get(i)  + helper(i,c-w.get(i)));
    // //     return dp[i][c];
    // // }
}
