class Solution {
    List<Integer> p ; 
    List<Integer> w ; 
    int[][] dp ;
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        p=profit;
        w=weight;
        dp = new int[p.size()][capacity+1];
        for(int i=0;i<p.size();i++)
        Arrays.fill(dp[i],-1);
        return helper(0,capacity);
    }

    public int helper(int i , int c) {
        if(i==p.size())
        return 0;
        if(dp[i][c]!=-1);
        else 
        dp[i][c] = Math.max(helper(i+1,c) , (c-w.get(i)) < 0 ? 0 : p.get(i)  + helper(i,c-w.get(i)));
        return dp[i][c];
    }
}
