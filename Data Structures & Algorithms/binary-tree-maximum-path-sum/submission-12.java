/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxPathSum(TreeNode root) {
        return dfs(root)[0];
    }

    public int[] dfs(TreeNode root) {
        if(root==null) 
        return new int[] {Integer.MIN_VALUE,0};

        int[] left = dfs(root.left);
        int[] right = dfs(root.right);

        int chainMax = (left[1] <0 && right[1]<0) ? 0 : Math.max(left[1],right[1]);
        int newChainMax = chainMax + root.val;

        int combChainMax = root.val;
        if(left[1]>=0)
        combChainMax+=left[1];
        if(right[1]>=0)
        combChainMax+=right[1];

        int max = Math.max(combChainMax,Math.max(newChainMax,Math.max(left[0],right[0])));

        return new int[] {max,newChainMax};
    }
}
