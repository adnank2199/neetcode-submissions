class Solution {
    int total ;
    int mid ; 
    int[][] cache ;
    public boolean canPartition(int[] nums) {
        for(int i : nums)
        total+=i;
        cache = new int[nums.length][total];
        for(int i=0 ; i<nums.length ;i++) 
        Arrays.fill(cache[i],-1);
        return helper(nums,0,0);
    }

    public boolean helper(int[] nums,int i ,int sum) {
        if(i==nums.length)
        return false ;

        if(cache[i][sum]==0)
        return true;
        if(cache[i][sum]==1)
        return false;

        if(sum==total-sum) 
        return true;

        cache[i][sum]=(helper(nums,i+1,sum) || helper(nums,i+1,sum+nums[i])) ? 0 : 1;

        return cache[i][sum] == 1 ? false : true;
    }
}
