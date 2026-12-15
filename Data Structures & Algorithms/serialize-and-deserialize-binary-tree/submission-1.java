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
    int i = 0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null){
            return "#";
        }
        return root.val + "," + serialize(root.left) + ","+ serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        return build(arr);
    }
    private TreeNode build(String[] arr){
        String s = arr[i++];
        if(s.equals("#")){
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(s));
        node.left = build(arr);
        node.right = build(arr);
        return node;
    }
}
