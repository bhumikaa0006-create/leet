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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans=new ArrayList<>();
        String s="";
        paths(root,s,ans);
        return ans;
    }
    public void paths(TreeNode root,String s,List<String> ans){
        if(root==null)
        return;
        s+=Integer.toString(root.val)+"->";
        if(root.left==null && root.right==null){
            String ss=s.substring(0,s.length()-2);
            ans.add(ss);
        }
        paths(root.left,s,ans);
        paths(root.right,s,ans);
        s=s.substring(0,s.length()-2);
    }
}