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
    public TreeNode str2tree(String s) {

        if(s.isEmpty()) {
            return null;
        }
        
        Stack<TreeNode> callStack = new Stack<>();
        int r = 0;

        while(r < s.length()) {

            char c = s.charAt(r);
            if(c != '(' && c != ')') {

                int endIndex = r;
                while(endIndex < s.length() && s.charAt(endIndex) != '(' && s.charAt(endIndex) != ')') {
                    endIndex++;
                }

                callStack.push(new TreeNode(Integer.parseInt(s.substring(r, endIndex))));
                r = endIndex - 1;
            }




            if(c == ')') {
                TreeNode child = callStack.pop();

                if(callStack.peek().left == null) {
                    callStack.peek().left = child;
                }
                else {
                    callStack.peek().right = child;
                }
            }

            r++;
        }

        return callStack.pop();
    }
}

/*

    build iteratively using a stack

    whenever open parentheses --> push to stack

    close parantheses --> pop from stack, assign as l/r child of peek of stack

    edge cases
        last element

        negative/multi digit numbers
    

*/