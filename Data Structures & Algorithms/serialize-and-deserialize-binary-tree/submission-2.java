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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<String> hash = new ArrayList<>();
        dfsSerialize(root,hash);
        return String.join(",",hash);
    }

    public void dfsSerialize(TreeNode root , List<String> hash) {
        if(root==null)
        hash.add("N");
        else {
        hash.add(String.valueOf(root.val));
        dfsSerialize(root.left,hash);
        dfsSerialize(root.right,hash);
        }{}
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] hash = data.split(",");
        int[] i = {0};
        return dfs(hash,i);
    }

    public TreeNode dfs(String[] hash , int[] i) {
        if(hash[i[0]].equals( "N"))
        {i[0]++; return null;}
        TreeNode node = new TreeNode(Integer.parseInt(hash[i[0]]));
        i[0]++;
        node.left=dfs(hash,i);
        node.right=dfs(hash,i);
        return node;
    }
}
