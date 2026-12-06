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
    public int goodNodes(TreeNode root) {
        int[] res = new int[1];
        res[0] = 0;
        dfs(root, -101, res);
        return res[0];
    }

    private void dfs(TreeNode cur, int maxVal, int[] res){
        if(cur==null) return;

        if(cur.val >= maxVal) {res[0]++; maxVal = cur.val;}
        dfs(cur.left, maxVal, res);
        dfs(cur.right, maxVal, res);
    }
}
