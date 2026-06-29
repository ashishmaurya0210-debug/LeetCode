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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> Oami = new ArrayList<>();

        if (root == null) {
            return Oami;
        }

        lOT(root, Oami);
        return Oami;
    }

    private void lOT(TreeNode root, List<List<Integer>> Oami) {

        Stack<List<Integer>> s = new Stack<>();
        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        q.add(null);

        List<Integer> currList = new ArrayList<>();

        while (!q.isEmpty()) {

            TreeNode currNode = q.remove();

            if (currNode == null) {
                s.push(new ArrayList<>(currList));
                currList.clear();

                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                currList.add(currNode.val);

                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
        while (!s.isEmpty()) {
            Oami.add(s.pop());
        }
    }
}