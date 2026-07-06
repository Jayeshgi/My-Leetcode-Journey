import java.util.*;

class Solution {

    // This list will store the answer.
    List<Integer> ans = new ArrayList<>();

    public List<Integer> postorderTraversal(TreeNode root) {

        // FIX 1:
        // Call the recursive helper method.
        postorder(root);

        // FIX 2:
        // Return the list instead of printing.
        return ans;
    }

    public void postorder(TreeNode root) {

        // FIX 3:
        // Base case
        if (root == null) {
            return;
        }

        // FIX 4:
        // Correct Postorder:
        // Left -> Right -> Root
        postorder(root.left);
        postorder(root.right);

        // FIX 5:
        // LeetCode TreeNode uses "val", not "data".
        ans.add(root.val);
    }
}