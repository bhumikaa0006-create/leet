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
 class Quad{
    int max;
    int min;
    int sum;
    boolean isBST;
    Quad(int max,int min,int sum,boolean isBST){
        this.max=max;
        this.min=min;
        this.sum=sum;
        this.isBST=isBST;
    }
 }
class Solution {
    int maxsum;
    public int maxSumBST(TreeNode root) {
        maxsum=0;
        helper(root);
        return maxsum;
    }
    Quad helper(TreeNode root){
        if(root==null)
        return new Quad(Integer.MIN_VALUE,Integer.MAX_VALUE,0,true);
        Quad lst=helper(root.left);
        Quad rst=helper(root.right);
        int max=Math.max(root.val,Math.max(lst.max,rst.max));
        int min=Math.min(root.val,Math.min(lst.min,rst.min));
        int sum=root.val+lst.sum+rst.sum;
        boolean isBST=lst.isBST && rst.isBST && lst.max<root.val && rst.min>root.val;
        if(isBST)
        maxsum=Math.max(maxsum,sum);
        return new Quad(max,min,sum,isBST);
    }
}