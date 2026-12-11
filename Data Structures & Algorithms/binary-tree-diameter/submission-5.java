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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] res = diameterHelper(root);
        return res[1] - 1;
    }

    public int[] diameterHelper(TreeNode root) {
        if(root == null) {
            return new int[]{0, 0};
        }

        int[] left = diameterHelper(root.left);
        int[] right = diameterHelper(root.right);

        int height = 1 + Math.max(left[0], right[0]);
        int diameter = 1 + left[0] + right[0];
        int maxDiameter = Math.max(left[1], right[1]);

        maxDiameter = Math.max(maxDiameter, diameter);

        return new int[]{height, maxDiameter};
    }
}
