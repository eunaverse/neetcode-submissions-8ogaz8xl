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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(root, 0, res);
        return res;
    }

    private void dfs(TreeNode cur, int depth, List<List<Integer>> res){
        if(cur==null) return;
        if(res.size()<=depth) res.add(new ArrayList<>());
        res.get(depth).add(cur.val);
        dfs(cur.left, depth+1, res);
        dfs(cur.right, depth+1, res);
    }
}