class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> postorder=new ArrayList<Integer>();
        traverse(root,postorder);
        return postorder;
    }
    public void traverse(TreeNode node,List<Integer> postorder){
        if(node==null){
            return;
        }
        traverse(node.left,postorder);
        traverse(node.right,postorder);
        postorder.add(node.val);
    }
}
