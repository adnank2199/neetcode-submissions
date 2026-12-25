class Solution {
    int[][] dp;
    public int maxCoins(int[] nums) {
        int[] n = new int[nums.length+2];
        n[0] = 1 ;
        n[nums.length+1] = 1;

        for(int i =0;i<nums.length;i++) {
            n[i+1] = nums[i];
        }

        dp = new int[n.length][n.length];
        for(int i =0;i<n.length;i++)
        Arrays.fill(dp[i] , -1);
        return helper(n,1,n.length-2);

        // for(int L=n.length-1 ;L>=0;L--) {
        //     for(int R=L;R<n.length;R++) {
        //         int max = 0 ;
        //         for(int i =L ; i<=R;i++) {
        //             int rest = (i==n.length-1) ? dp[L][i-1] : dp[L][i-1] + dp[i+1][R];
        //             max = Math.max(max , rest + n[L-1] * n[i] * n[R+1]);
        //             dp[L][R] = max ;
        //         }
        //     }
        // }
        // return dp[1][n.length-2];
    }
    public int helper(int[] n ,int L ,int R) {
        if(L>R)
        return 0;
        int max =0 ;

        if(dp[L][R]!=-1)
        return dp[L][R];

        for(int i = L ;i<=R ;i++) {
            max = Math.max(max,helper(n,L,i-1)+helper(n,i+1,R)+(n[L-1] * n[i] * n[R+1]));
        }

        return dp[L][R] = max ; 
    }
}
 