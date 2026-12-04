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

    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        
        dfs(root, targetSum, 0, new ArrayList<Integer>());
        return res;
    }

    private void dfs(TreeNode root, int targetSum, int curr, List<Integer> path) {

        if(root == null) {
            return;
        }

        curr += root.val;
        path.add(root.val);

        if(root.left == null && root.right == null) {

            if(curr == targetSum) {
                res.add(new ArrayList<>(path));
            }
            
        }

        dfs(root.left, targetSum, curr, path);
        dfs(root.right, targetSum, curr, path);

        curr -= root.val;
        path.remove(path.size() - 1);
        
    }
}

/*

    same as path sum one

    keep track of the current path add it to res if == good

*/