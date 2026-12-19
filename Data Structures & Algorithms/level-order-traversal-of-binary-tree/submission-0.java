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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> nodeQueue = new ArrayDeque<>();
        List<List<Integer>> levelNodes = new ArrayList<>();

        if (root!=null){
            nodeQueue.offer(root);
        } 

        while(nodeQueue.size()>0){
            List<Integer> tempList = new ArrayList<>();
            int queueSize = nodeQueue.size();
            for(int i=0;i<queueSize;i++){
                TreeNode curr = nodeQueue.poll();
                tempList.add(curr.val);
                if(curr.left!=null)
                    nodeQueue.offer(curr.left);
                if(curr.right!=null)
                    nodeQueue.offer(curr.right);
            }
            levelNodes.add(tempList);
        }
        return levelNodes;
    }
}
