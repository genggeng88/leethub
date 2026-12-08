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
    public int longestZigZag(TreeNode root) {
        if (root == null) return 0;
        int[] globalMax = new int[]{0};
        dfs(root.left, 0, globalMax, true);
        dfs(root.right, 0, globalMax, false);
        return globalMax[0];
    }

    private void dfs(TreeNode root, int cnt, int[] globalMax, boolean left) {
        if (root == null) return;
        if (left) {
            dfs(root.left, 0, globalMax, true);
            globalMax[0] = Math.max(globalMax[0], cnt + 1);
            dfs(root.right, cnt + 1, globalMax, false);
        }
        else {
            globalMax[0] = Math.max(globalMax[0], cnt + 1);
            dfs(root.left, cnt + 1, globalMax, true);
            dfs(root.right, 0, globalMax, false);
        }
    }
}