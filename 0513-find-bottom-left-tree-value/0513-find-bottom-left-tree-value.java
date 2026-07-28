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
 class pair{
    TreeNode node;
    int level;
    pair(TreeNode node,int level){
        this.node=node;
        this.level=level;
    }
 }
class Solution {
    public int findBottomLeftValue(TreeNode root) {
        int l=levels(root)-1;
        Queue<pair> q=new LinkedList<>();
        
        q.add(new pair(root,0));
        while(q.size()>0){
            pair front=q.remove();
            if(front.level==l)
            return front.node.val;
            if(front.node.left!=null)
            q.add(new pair(front.node.left,front.level+1));
            if(front.node.right!=null)
            q.add(new pair(front.node.right,front.level+1));
        }
        return 0;
    }
    public int levels(TreeNode root){
        if(root==null)
        return 0;
        return 1+Math.max(levels(root.left),levels(root.right));
    }
}