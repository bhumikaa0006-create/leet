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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n=preorder.length;
        return build(0,n-1,0,n-1,preorder,inorder);
    }
    public TreeNode build(int prelo,int prehi,int inlo,int inhi, int preorder[],int inorder[]){
        if(prelo>prehi || inlo>inhi)
        return null;
        int v=preorder[prelo];
        TreeNode root=new TreeNode(v);
        int r=0;
        for(int i=inlo;i<=inhi;i++){
            if(inorder[i]==v){
                r=i;
                break;
            }
        }
        int count=r-inlo;
        root.left=build(prelo+1,prelo+count,inlo,r-1,preorder,inorder);
        root.right=build(prelo+count+1,prehi,r+1,inhi,preorder,inorder);
        return root;
    }
}