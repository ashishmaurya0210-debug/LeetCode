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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newNode = new TreeNode(val);
        if(root == null) {
            return newNode;
        }

        return insert(root , val);
    }
    private TreeNode insert(TreeNode root , int val) {
        // TreeNode newNode = new TreeNode(val);

        if(root.left == null && root.val > val) {
            root.left = new TreeNode(val);
            return root;
        }

        if(root.right == null && root.val < val) {
            root.right = new TreeNode(val);
            return root;
        }

        if(root.val > val) {
            root.left = insert(root.left , val);
        } else {
            root.right = insert(root.right , val);
        }
        return root;
    }
}