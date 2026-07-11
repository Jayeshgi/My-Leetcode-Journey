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

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {

        // If first tree is empty
        if (root1 == null) {
            return root2;
        }

        // If second tree is empty
        if (root2 == null) {
            return root1;
        }

        // Merge current node values
        root1.val = root1.val + root2.val;

        // Merge left subtree
        root1.left = mergeTrees(root1.left, root2.left);

        // Merge right subtree
        root1.right = mergeTrees(root1.right, root2.right);

        // Return merged tree
        return root1;
    }
}