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

        LinkedList<List<Integer>> ll = new LinkedList<>();
        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> currList = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode currNode = q.remove();

                currList.add(currNode.val); 

                if (currNode.left != null) {
                    q.add(currNode.left);
                }

                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
            ll.addFirst(currList);   
        }
        Oami.addAll(ll);   
    }
}