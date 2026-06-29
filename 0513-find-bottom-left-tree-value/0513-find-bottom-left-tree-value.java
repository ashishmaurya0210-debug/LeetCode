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
    public int findBottomLeftValue(TreeNode root) {
        List<List<Integer>> Oami = new ArrayList<>();
        lOT(root , Oami);

        // List<Integer> value = new ArrayList<>(Oami.get(Oami.size()-1));
        // return value.get(0);
        return Oami.get(Oami.size() - 1).get(0);
    }

    private void lOT(TreeNode root , List<List<Integer>> Oami) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        List<Integer> currList = new ArrayList<>();

        while(!q.isEmpty()) {
            TreeNode currNode = q.remove();
            if(currNode == null) {
                Oami.add(new ArrayList<>(currList));
                currList.clear();
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                currList.add(currNode.val);
                if(currNode.left != null) {
                    q.add(currNode.left);
                }
                if(currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }
}