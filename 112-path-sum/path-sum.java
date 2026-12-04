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

    private boolean ans = false;

    public boolean hasPathSum(TreeNode root, int targetSum) {
        
        dfs(root, targetSum, 0);

        return ans;
    }


    private void dfs(TreeNode root, int targetSum, int curr) {

        if(root == null || ans == true) {
            return;
        }

        curr += root.val;
        if(curr == targetSum && root.left == null && root.right == null) {
            ans = true;
            return;
        }

        dfs(root.left, targetSum, curr);
        dfs(root.right, targetSum, curr);

    }
    
}