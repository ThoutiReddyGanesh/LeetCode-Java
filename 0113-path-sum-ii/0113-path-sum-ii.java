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
    void fun(TreeNode root,int t,int sum,ArrayList<Integer> al,List<List<Integer>>ans){
        if(root==null) return;
        al.add(root.val);
        sum+=root.val;
        if(root.left==null && root.right==null){
            if(sum==t)
            ans.add(new ArrayList<>(al));
        }
        fun(root.left,t,sum,al,ans);
        fun(root.right,t,sum,al,ans);
        al.remove(al.size()-1);
        
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        int sum=0;
        ArrayList<Integer> al=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        fun(root,targetSum,0,al,ans);
    return ans;
    }
}