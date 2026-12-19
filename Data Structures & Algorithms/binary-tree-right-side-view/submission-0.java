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
    int depth;
    List<Integer> res;
    public List<Integer> rightSideView(TreeNode root) {
        depth = 0;
        res = new ArrayList<>();
        dfs(root, 0);
        return res;
    }

    public void dfs(TreeNode root, int curDepth){
        if (root == null) return;
        if (curDepth == depth){
            res.add(root.val);
            depth++;
        }
        dfs(root.right, curDepth + 1);
        dfs(root.left, curDepth + 1);
    }
}
