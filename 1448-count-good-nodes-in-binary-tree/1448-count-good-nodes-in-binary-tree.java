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
    int count = 0;

    public int goodNodes(TreeNode root) {
        int max = root.val;

        // if(root.left.val > root.val || root.right > root.val) {
        //     count++;
        // }
        solve(root , max);
        return count;
    }

    private void solve(TreeNode root , int max) {
        if(root == null) {
            return;
        }

        if(root.val >= max) {
            count++;
        }

        max = Math.max(root.val , max);
        
        solve(root.left , max);
        solve(root.right , max);
    }
}