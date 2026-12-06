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
    public boolean isBalanced(TreeNode root) {
        boolean[] res = new boolean[1];
        res[0] = true;
        dfs(root, res);
        return res[0];
    }

    private int dfs(TreeNode cur, boolean[] res){
        if(res[0]==false) return 0;
        if(cur==null) return 0;

        int left = dfs(cur.left, res) + 1;
        int right = dfs(cur.right, res) + 1;
        if(Math.abs(left-right) > 1) res[0] = false;
        return Math.max(left, right);
    }
}
