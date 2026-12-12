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
    HashMap<Integer,Integer> map = new HashMap<>();
    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }
        return recursion(preorder, 0,preorder.length - 1);
    }
    private TreeNode recursion(int[] preorder, int left, int right){
        if(left > right){
            return null;
        }
        TreeNode node = new TreeNode(preorder[index++]);
        int orderindex = map.get(node.val);
        node.left = recursion(preorder,left,orderindex - 1);
        node.right = recursion(preorder,orderindex + 1,right);
        return node;
    }
}
