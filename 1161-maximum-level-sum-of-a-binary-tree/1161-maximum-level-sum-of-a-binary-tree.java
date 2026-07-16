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
    public int maxLevelSum(TreeNode root) {
        int max=Integer.MIN_VALUE;
        int maxlevel=1;
        int level=1;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            int s=q.size();
            int sum=0;
            for(int i=0;i<s;i++){
                TreeNode f=q.remove();
                sum+=f.val;
                if(f.left!=null)
                q.add(f.left);
                if(f.right!=null)
                q.add(f.right);
            }
            if(sum>max){
                max=sum;
                maxlevel=level;
            }
            level++;
        }
        return maxlevel;
    }
}