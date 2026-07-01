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
    public int maxLevelSum(TreeNode root) {
        List<List<Integer>> Oami = new ArrayList<>();
        lOT(root , Oami);

        int max = Integer.MIN_VALUE;
        int level = 0;

        for(int i = 0 ; i < Oami.size() ; i++) {
            List<Integer> currList = new ArrayList<>(Oami.get(i));
            int currSum = 0;
            for(int j = 0 ; j < currList.size() ; j++) {
                currSum += currList.get(j);
            }
            if(currSum > max) {
                level = i+1;
                max = currSum;
            }
        }
        return level;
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