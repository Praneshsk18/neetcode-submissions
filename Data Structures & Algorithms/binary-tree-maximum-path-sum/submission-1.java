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
    int answer = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        recursion(root);
        return answer;
    }
    private int recursion(TreeNode node){
        if(node == null){
            return 0;
        }
        int left = Math.max(0,recursion(node.left));
        int right = Math.max(0,recursion(node.right));
        answer = Math.max(answer,left + right + node.val);
        return node.val + Math.max(left,right);
    }
}
