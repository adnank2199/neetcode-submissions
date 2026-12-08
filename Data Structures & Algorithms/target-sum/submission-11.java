class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int max = 0; 
        for(int i : nums) 
        max+=i;

        if(target>max && target>0)
        return 0 ;
        if(target<max*-1 && target<0)
        return 0;

        int[] prev = new int[max*2+1];
        prev[target+max] = 1;

        int row = nums.length-1;

        while(row>=0) {
            int col = 0;
            int[] curr = new int[prev.length];

            while(col<prev.length) {
                int add = col+nums[row] > max*2 ? 0 : prev[col+nums[row]];
                int sub = col-nums[row] < 0 ? 0 : prev[col-nums[row]];
                curr[col]=add+sub;
                col++;
            }
            prev=curr;
            row--;
        }
        return prev[max];
    }
}
