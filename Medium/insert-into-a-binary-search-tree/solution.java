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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        root = insertRec(root, val);
        return root;
    }

    public TreeNode insertRec(TreeNode root, int val){
        if(root == null)
            root = new TreeNode(val);
        if (root.val > val){
            root.left = insertRec(root.left, val);
        }else if (root.val < val){
            root.right = insertRec(root.right, val);
        }

        return root;
    }
}
