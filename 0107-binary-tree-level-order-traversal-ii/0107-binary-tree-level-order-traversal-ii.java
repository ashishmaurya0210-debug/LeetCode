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
        if(root == null) {
            return Oami;
        }
        return levelOrderBottomTraversal(root , Oami);
    }

    private List<List<Integer>> levelOrderBottomTraversal(TreeNode root , List<List<Integer>> Oami) {
        // Stack<TreeNode> stack = new LinkedList<>();
        List<List<Integer>> Omi = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        List<Integer> currList = new ArrayList<>();
        while(!q.isEmpty()) {
            TreeNode currNode = q.remove();
            if(currNode == null) {
                Omi.add(new ArrayList<>(currList));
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
        for(int i = Omi.size() - 1 ; i >= 0 ; i--) {
            Oami.add(Omi.get(i));
        }
        return Oami;
    }
}