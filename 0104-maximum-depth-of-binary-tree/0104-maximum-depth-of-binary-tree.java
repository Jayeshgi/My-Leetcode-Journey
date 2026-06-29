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
    private int  answer;
    public void maxDepthhelper(TreeNode node, int depth){
        if(node == null){
            return;
        }
            answer = Math.max(answer,depth);
            maxDepthhelper(node.left,depth+1);
            maxDepthhelper(node.right,depth+1);
        
        
    }
    public int maxDepth(TreeNode root) {
        answer=0;
        maxDepthhelper(root, 1);
        return answer;
    }
}