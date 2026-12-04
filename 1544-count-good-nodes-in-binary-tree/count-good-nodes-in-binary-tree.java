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

    int count = 0;

    public int goodNodes(TreeNode root) {
        

        dfs(root, root.val);

        return count;
    }

    private void dfs(TreeNode root, int lim) {

        if(root == null) {
            return;
        }

        if(root.val >= lim) {
            count++;
            lim = root.val;
        }


        dfs(root.left, lim);
        dfs(root.right, lim);
    }
}

/*

    dfs through the tree

    keep track of the greatest val seen in the path

    if node > greatest --> increment count + greatest

    return count

*/