class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        return inorder(root,new ArrayList<Integer>());
    }

    public List<Integer> inorder(TreeNode root,List<Integer> result){
        if(root==null){
            return result;
        }
        inorder(root.left,result);
        result.add(root.val);
        inorder(root.right,result);
        return result;
    }
}