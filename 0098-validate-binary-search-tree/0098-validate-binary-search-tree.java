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

    // Helper function
    public boolean validate(TreeNode root, long min, long max) {

        // Empty tree is always valid
        if (root == null) {
            return true;
        }

        // Current node must lie within the allowed range
        if (root.val <= min || root.val >= max) {
            return false;
        }

        // Check left and right subtrees with updated ranges
        return validate(root.left, min, root.val)
            && validate(root.right, root.val, max);
    }

    public boolean isValidBST(TreeNode root) {

        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);

    }
}