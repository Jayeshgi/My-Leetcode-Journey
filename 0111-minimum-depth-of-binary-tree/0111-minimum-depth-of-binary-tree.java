class Solution {

    public int minDepth(TreeNode root) {

        // Base case:
        // If the tree is empty, its minimum depth is 0.
        if (root == null) {
            return 0;
        }

        // If there is no left child,
        // we must go through the right subtree.
        if (root.left == null) {
            return minDepth(root.right) + 1;
        }

        // If there is no right child,
        // we must go through the left subtree.
        if (root.right == null) {
            return minDepth(root.left) + 1;
        }

        // If both children exist,
        // choose the smaller depth.
        int leftDepth = minDepth(root.left);
        int rightDepth = minDepth(root.right);

        return Math.min(leftDepth, rightDepth) + 1;
    }
}