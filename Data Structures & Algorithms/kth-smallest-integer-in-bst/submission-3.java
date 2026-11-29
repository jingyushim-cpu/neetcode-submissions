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

    PriorityQueue<Integer> q;
    int capacity;

    public int kthSmallest(TreeNode root, int k) {
        q = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
        capacity = k;
        dfs(root);

        return q.peek();
    }

    private void dfs(TreeNode node){
        if(node == null) return;

        q.add(node.val);

        if(q.size() > capacity) q.poll();

        dfs(node.left);
        dfs(node.right);

    }
}
