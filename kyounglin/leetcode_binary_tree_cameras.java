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

    public int minCameraCover(TreeNode root) {
        int[] dp = dfs(root);
        return Math.min(dp[0], dp[1]);
    }

    public int[] dfs(TreeNode node) {
        if (node == null) {
            return new int[]{1000000, 0, 0};
        }
        int[] dp = new int[3];
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        dp[0] = 1
        +Math.min(left[0],Math.min(left[1], left[2]))
        +Math.min(right[0], Math.min(right[1], right[2]));
        dp[1] = Math.min(
            left[0]+Math.min(right[0], right[1]),
            right[0]+Math.min(left[0], left[1])
        );
        dp[2] = left[1]+right[1];
        return dp;
    }
}