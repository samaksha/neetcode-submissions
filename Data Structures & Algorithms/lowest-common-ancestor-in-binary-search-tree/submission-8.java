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
    private boolean findPathToNode(TreeNode root, TreeNode target, List<TreeNode> path){
        if(root == null) {
            return false;
        }

        path.add(root);

        if(root.val == target.val) {
            return true;
        }
        
        if(findPathToNode(root.left, target, path) || findPathToNode(root.right, target, path)) {
            return true;
        }

        path.remove(root);
        return false;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathToNodeP = new ArrayList<>();
        List<TreeNode> pathToNodeQ = new ArrayList<>();

        findPathToNode(root, p, pathToNodeP);
        findPathToNode(root, q, pathToNodeQ);

        TreeNode result = null;

        for(int i = 0; i < pathToNodeP.size(); i++) {
            if(pathToNodeQ.size() >= (i+1) && pathToNodeP.get(i) == pathToNodeQ.get(i)) {
                result = pathToNodeP.get(i);
            }
        }

        return result;
    }
}
