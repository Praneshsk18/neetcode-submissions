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
    int count;
    int an = 0;
    public int kthSmallest(TreeNode root, int k) {
        count = k;
        recur(root);
        return an;
    }
    private void recur(TreeNode node){
        if(node == null){
            return;
        }
        recur(node.left);
        count--;
        if(count == 0){
            an = node.val;
            return;
        }
        recur(node.right);
    }
}
