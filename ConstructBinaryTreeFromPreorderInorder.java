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
    int preIndex=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder==null || inorder==null || preorder.length==0){
            return null;
        }
        preIndex=0;
        return construct(preorder,inorder,0,inorder.length-1);
    }
    TreeNode construct(int[] preorder,int[] inorder,int inStart,int inEnd){
        if(inStart>inEnd){
            return null;
        }
        TreeNode root=new TreeNode(preorder[preIndex++]);
        int inIndex=-1;
        for(int i=inStart;i<=inEnd;i++){
            if(root.val==inorder[i]){
                inIndex=i;
                break;
            }
        }
        root.left=construct(preorder,inorder,inStart,inIndex-1);
        root.right=construct(preorder,inorder,inIndex+1,inEnd);
        return root;
    }
}
