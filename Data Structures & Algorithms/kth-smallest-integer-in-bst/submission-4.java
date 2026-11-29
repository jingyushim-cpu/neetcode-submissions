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

    int ans;
    int capacity;

    public int kthSmallest(TreeNode root, int k) {
        capacity = k;
        ans = 0;
        dfs(root);

        return ans;
    }

    private void dfs(TreeNode node){
        if(node == null || capacity == 0) return;

        dfs(node.left);
        capacity--;

        if(capacity == 0){
            ans = node.val;
            return;
        }

        dfs(node.right);
    }
}
