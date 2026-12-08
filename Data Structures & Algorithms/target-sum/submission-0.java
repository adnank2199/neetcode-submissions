class Solution {
    int t ;
    int[][] cache ;
    int min , max ;
    public int findTargetSumWays(int[] nums, int target) {
        max = 0 ; 
        min = 0 ;
        for(int i : nums) {
            max+=i;
            min-=i;
        }
        t=target;
        cache = new int[nums.length][max*2+1];
        for(int i =0 ;i<nums.length;i++) 
        Arrays.fill(cache[i],Integer.MAX_VALUE);
        return helper(nums,0,0);
    }
    public int helper(int[] nums,int i,int curr) {
        if(curr==t && i==nums.length)
        return 1 ;
        if(i==nums.length)
        return 0 ;
        if(cache[i][curr-min]!=Integer.MAX_VALUE);
        else
        cache[i][curr-min] = helper(nums,i+1,curr-nums[i]) + helper(nums,i+1,curr+nums[i]);
        return cache[i][curr-min];
    }
}
