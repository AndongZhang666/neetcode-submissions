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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        ArrayList<Integer> pList = new ArrayList<>();
        ArrayList<Integer> qList = new ArrayList<>();
        traverse(pList, p);
        traverse(qList, q);
        System.out.println(pList);
        System.out.println(qList);
        if (pList.equals(qList)) {
            return true;
        } else {
            return false;
        }

    }

    public void traverse(ArrayList<Integer> list, TreeNode node){
        if (node == null) {
            list.add(null);
            return;
        }

        list.add(node.val);
        traverse(list, node.left);
        traverse(list, node.right);
    }
}
