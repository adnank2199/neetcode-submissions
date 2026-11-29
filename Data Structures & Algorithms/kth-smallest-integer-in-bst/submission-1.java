/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    int limit ;
    int ans=-1 ;
    int counter = 0;
    public int kthSmallest(TreeNode root, int k) {
        limit = k;
        in(root);
        return ans ;
    }

    public void in(TreeNode root) {
        if(root==null || ans != -1)
        return ;

        in(root.left);
        counter++;
        if(counter == limit) 
        {ans=root.val ; return;}
        in(root.right);
        return ;
    }
}