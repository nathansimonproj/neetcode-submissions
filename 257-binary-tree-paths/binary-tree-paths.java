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

    List<String> ans = new ArrayList<>();
    boolean first = true;

    public List<String> binaryTreePaths(TreeNode root) {
        

        String path = "";
        dfs(root, path, first);

        return ans;
    }

    private void dfs(TreeNode root, String path, boolean first) {

        if(root == null) {
            return;
        }

        if(first) {
            path += root.val;
            first = false;
        }

        else {
            path += "->" + root.val;
        }

        if(root.left == null && root.right == null) {
            ans.add(path);
        }

        dfs(root.left, path, first);
        dfs(root.right, path, first);

    }


}