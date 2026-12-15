/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode fun(TreeNode root,int p,int q){
        if(root==null) return null;
        if(root.val==p && root.val==q) return root ;
        else if(root.val>p && root.val>q) return fun(root.left,p,q);
        else if(root.val<p && root.val<q) return fun(root.right,p,q);
        return root;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return fun(root,p.val,q.val);   
    }
}
