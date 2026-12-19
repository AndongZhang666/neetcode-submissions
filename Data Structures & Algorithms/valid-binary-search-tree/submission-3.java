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
    public boolean isValidBST(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean dfs(TreeNode root, int min, int max){
        if (root == null) return true;

        if (!dfs(root.left, min, Math.min(max, root.val)) || !dfs(root.right, Math.max(min, root.val), max)) return false;

        if (root.left != null){
            int l = root.left.val;
            if (l >= root.val || l >= max || l <= min){
                return false;
            }
        }
        if (root.right != null){
            int r = root.right.val;
            if (r <= root.val || r >= max || r <= min){
                return false;
            }
        }
        return true;
    }
}
