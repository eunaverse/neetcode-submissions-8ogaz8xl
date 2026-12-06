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
    private int count;
    private int result;

    public int kthSmallest(TreeNode root, int k) {
        count = k;
        dfs(root);
        return result;
    }

    private void dfs(TreeNode cur) {
        if (cur == null || count == 0) return;

        dfs(cur.left);

        if (count == 0) return;

        // 현재 노드를 방문할 때 count 감소
        if (--count == 0) {
            result = cur.val;
            return;
        }

        dfs(cur.right);
    }
}