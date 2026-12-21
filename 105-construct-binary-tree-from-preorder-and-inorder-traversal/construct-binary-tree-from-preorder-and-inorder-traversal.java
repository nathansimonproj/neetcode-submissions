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

    int idx = 0;
    Map<Integer, Integer> mp = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        for(int i = 0; i < inorder.length; i++) {
            mp.put(inorder[i], i);
        }

        return dfs(preorder, 0, inorder.length - 1);


    }

    private TreeNode dfs(int[] preorder, int l, int r) {

        if(l > r) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[idx]);
        int mid = mp.get(preorder[idx]);
        idx++;

        root.left = dfs(preorder, l, mid - 1);
        root.right = dfs(preorder, mid + 1, r);

        return root;


    }
}


/*

    
    create an idx map of our inorder traversal

    use that as the midpoint for what is before and after our root

    root = preorder[ global idx ]

    left is the left of ur root

    right is the right of ur root


*/