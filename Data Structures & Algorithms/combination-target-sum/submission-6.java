class Solution {
    int t;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        t = target;
        helper(nums,0,0,ans,curr); return ans;
    }

    public void helper(int[] nums , int i , int sum , List<List<Integer>> ans , List<Integer> curr) {
        if(t==sum) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==nums.length)
        return;

        if(t>=sum + nums[i])
        {curr.add(nums[i]);
        helper(nums,i,sum+nums[i],ans,curr);
        curr.remove(curr.size()-1);}
        helper(nums,i+1,sum,ans,curr);
    }
}