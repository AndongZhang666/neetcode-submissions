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
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return max;
    }

    public int dfs(TreeNode node){
        if (node == null) return -1;
        int maxLeft = dfs(node.left) + 1;
        int maxRight = dfs(node.right) + 1;
        max = Math.max(maxLeft + maxRight, max);
        return Math.max(maxLeft, maxRight);
    }
}
