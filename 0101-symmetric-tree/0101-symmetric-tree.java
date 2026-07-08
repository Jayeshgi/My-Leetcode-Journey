class Solution {

    public boolean isSymmetric(TreeNode root) {

        if (root == null) {
            return true;
        }

        return isMirror(root.left, root.right);
    }

    public boolean isMirror(TreeNode left, TreeNode right) {

        // Both are null
        if (left == null && right == null) {
            return true;
        }

        // One is null
        if (left == null || right == null) {
            return false;
        }

        // Values don't match
        if (left.val != right.val) {
            return false;
        }

        // Compare mirror children
        return isMirror(left.left, right.right) &&
               isMirror(left.right, right.left);
    }
}