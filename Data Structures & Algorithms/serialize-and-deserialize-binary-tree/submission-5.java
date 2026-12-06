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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "#";

        StringBuilder stb = new StringBuilder();
        helper(root, stb);
        return stb.toString();
    }

    void helper(TreeNode cur, StringBuilder stb){
        if(cur==null){
            stb.append("#,");
            return;
        }
        stb.append(cur.val).append(",");
        helper(cur.left, stb);
        helper(cur.right, stb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        return deHelper(List.of(data.split(",")), new int[1]);
    }

    TreeNode deHelper(List<String> data, int[] idx){
        if(idx[0]==data.size()){
            return null;
        }

        String cur = data.get(idx[0]++);
        if(cur.equals("#")){
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(cur));
        node.left = deHelper(data, idx);
        node.right = deHelper(data, idx);
        return node;
    }
}
