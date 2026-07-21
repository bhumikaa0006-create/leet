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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n=inorder.length;
        return build(0,n-1,0,n-1,inorder,postorder);
    }
    public TreeNode build(int postlo,int posthi,int inlo,int inhi,int inorder[],int postorder[]){
        if(postlo>posthi || inlo>inhi)
        return null;
        int v=postorder[posthi];
        TreeNode root=new TreeNode(v);
        int r=0;
        for(int i=inlo;i<=inhi;i++){
            if(inorder[i]==v){
                r=i;
                break;
            }
        }
        int count=r-inlo;
        root.left=build(postlo,postlo+count-1,inlo,r-1,inorder,postorder);
        root.right=build(postlo+count,posthi-1,r+1,inhi,inorder,postorder);
        return root;
    }
}