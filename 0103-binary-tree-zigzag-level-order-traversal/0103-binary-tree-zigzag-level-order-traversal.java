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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
       // List<Integer> arr=new ArrayList<>();
       if(root==null)
       return ans;;
         Queue<TreeNode> q= new LinkedList<>();
        boolean fg=true;
        q.add(root);
        while(q.size()>0){
            int s=q.size();
            List<Integer> ar= new ArrayList<>();
            for(int i=0;i<s;i++){
                TreeNode f=q.remove();
                ar.add(f.val);
                if(f.left!=null)
                q.add(f.left);
                if(f.right!=null)
                q.add(f.right);
            }
            if(!fg)
            Collections.reverse(ar);
            
            ans.add(ar);
            fg=!fg;

        }
        return ans;
    }
    
}