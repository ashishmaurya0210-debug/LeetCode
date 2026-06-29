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
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> Oami = new ArrayList<>();
        
        if (root == null) {
            return Oami;
        }

        helper(root , Oami);
        return Oami;
    }

    private void helper(TreeNode root , List<Integer> Oami) {
        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        // q.add(null);

        while(!q.isEmpty()) {
            int size = q.size();

            int max = Integer.MIN_VALUE;

            for(int i = 0 ; i < size ; i++) {
                TreeNode currNode = q.remove();
                if(currNode.val > max) {
                    max = currNode.val;
                }

                if(currNode.left != null) {
                    q.add(currNode.left);
                }

                if(currNode.right != null) {
                    q.add(currNode.right);
                }
            }
            Oami.add(max);
        }
    }
}