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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> Oami = new ArrayList<>();
        getAllPath(root1 , Oami);
        getAllPath(root2 , Oami);

        Collections.sort(Oami);
        return Oami;
    }

    private void getAllPath(TreeNode root , List<Integer> Oami) {
        if(root == null) {
            return;
        }

        Oami.add(root.val);

        getAllPath(root.left , Oami);
        getAllPath(root.right , Oami);
    }
}