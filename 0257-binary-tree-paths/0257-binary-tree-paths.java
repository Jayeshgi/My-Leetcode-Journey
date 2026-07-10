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
    public void helper(TreeNode root, String path, List<String> ans) {

        // Base case
        if (root == null) {
            return;
        }

        // If this is a leaf node
        if (root.left == null && root.right == null) {

            // Save the complete path
            ans.add(path);
            return;
        }

        // Go to left subtree
        if (root.left != null) {
            helper(root.left, path + "->" + root.left.val, ans);
        }

        // Go to right subtree
        if (root.right != null) {
            helper(root.right, path + "->" + root.right.val, ans);
        }
    }

    public List<String> binaryTreePaths(TreeNode root) {

        List<String> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        // Start path with root value
        helper(root, String.valueOf(root.val), ans);

        return ans;
    }
}