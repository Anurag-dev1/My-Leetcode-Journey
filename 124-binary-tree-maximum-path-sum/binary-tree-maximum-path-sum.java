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
    int result ;
    private int solve(TreeNode root){
        if(root == null)
        return 0;

        int l = solve(root.left);
        int r = solve(root.right);

        int downres = l + r + root.val;
        int betterres = Math.max(l , r) + root.val;
        int rootisbest = root.val;

        int best = Math.max(Math.max(downres,betterres),rootisbest);

        result = Math.max(best , result);

        return Math.max(rootisbest , betterres);
    }

    public int maxPathSum(TreeNode root) {
        result = Integer.MIN_VALUE;
        solve(root);

        return result;
    }
}