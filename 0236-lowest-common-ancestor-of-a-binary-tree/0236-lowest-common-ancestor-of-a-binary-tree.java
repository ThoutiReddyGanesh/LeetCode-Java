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
        else if(root.val==p || root.val==q) return root;
        TreeNode left=fun(root.left,p,q);
        TreeNode right=fun(root.right,p,q);
        if(left!=null && right!=null) return root;
        if(left!=null) return left;
        return right;

    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return fun(root,p.val,q.val);
        
    }
}