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

    // Stores the maximum diameter found so far
    int diameter = 0;

    // Returns the height of the subtree
    public int height(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Height of left subtree
        int leftHeight = height(root.left);

        // Height of right subtree
        int rightHeight = height(root.right);

        // Diameter passing through current node
        diameter = Math.max(diameter, leftHeight + rightHeight);

        // Return height of current node
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        // Calculate heights (this also updates diameter)
        height(root);

        return diameter;
    }
}