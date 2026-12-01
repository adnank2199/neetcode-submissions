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
    int counter = 0 ;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder,inorder,0,preorder.length-1);
    }

    public TreeNode helper(int[] preorder, int[] inorder ,int L , int R ) {
        if(L>R || R<0 || L>preorder.length)
        return null;
        int curr =  0;

        for(int i =L;i<=R;i++) {
            if(inorder[i] == preorder[counter])
            curr=i;
        }

        TreeNode root = new TreeNode(inorder[curr]);
        counter++;
        root.left=helper(preorder,inorder,L,curr-1);
        root.right=helper(preorder,inorder,curr+1,R);

        return root;
    }
}