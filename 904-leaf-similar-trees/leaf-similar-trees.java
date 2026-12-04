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

    private List<Integer> l1 = new ArrayList<>();
    private List<Integer> l2 = new ArrayList<>();

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {

        dfs(root1, l1);
        dfs(root2, l2);

        if (l1.size() != l2.size()) {
            return false;
        }

        return l1.equals(l2);

    }

    private void dfs(TreeNode root, List<Integer> leaves) {

        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {

            leaves.add(root.val);

        }

        dfs(root.left, leaves);
        dfs(root.right, leaves);

    }
}

/*

    approach one, create a list for each, O(n) extra space

    dfs follows the same order, so may be able to skip the extra space

    lets code up the extra space solution first

*/