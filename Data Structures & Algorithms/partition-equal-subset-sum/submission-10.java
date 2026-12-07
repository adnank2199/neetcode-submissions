class Solution {
    int total ;
    public boolean canPartition(int[] nums) {
        for(int i : nums)
        total+=i;
        
        boolean[] prev = new boolean[total+1];

        int row = nums.length-1;

        while(row>=0) {
            
            boolean[] curr = new boolean[total+1];
            int col =0;
            while(col<total+1) {
                boolean add = (col + nums[row] <= total) ? prev[col+nums[row]] : false;
                boolean skip = prev[col];
                
                curr[col]=add || skip || total-col==col;
                col++;
            }
            prev=curr;
            row--;
        }
        return prev[0];
    }
}
