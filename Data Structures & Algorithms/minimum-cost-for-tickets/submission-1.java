class Solution {
    int[] d ;
    int[] dp ;
    public int mincostTickets(int[] days, int[] costs) {
        d = new int[] {1,7,30};
        dp = new int[days.length];
        Arrays.fill(dp,-1);
        return helper(days,costs,0);
    }

    public int helper(int[] days, int[] costs, int itr) {
        if(itr>=days.length)
        return 0;

        if(dp[itr]!=-1);
        else
        {int cost = Integer.MAX_VALUE;

        for(int i=0;i<costs.length;i++) {
            int day = days[itr];
            int upto = d[i] + day;

            int newitr = days.length;

            for(int j =itr;j<days.length;j++) {
                if(days[j] >= upto)
                {newitr = j ;break;}
            }

            cost = Math.min(cost , costs[i] + helper(days,costs,newitr));
            dp[itr]=cost;
        }}

        return dp[itr];

    }
}