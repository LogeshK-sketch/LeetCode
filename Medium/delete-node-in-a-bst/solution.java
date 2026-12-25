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
    public TreeNode deleteNode(TreeNode root, int key) {
        root = deleteRec(root, key);
        return root;
    }

    public TreeNode deleteRec(TreeNode root, int val){
        if(root == null){
            return root;
        }

        if(root.val > val){
            root.left = deleteRec(root.left, val);
        }
        else if(root.val < val){
            root.right = deleteRec(root.right, val);
        }
        else{
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }
            root.val = MinVal(root.right);
            root.right = deleteRec(root.right, root.val);
        }
        return root;
    }
    public int MinVal(TreeNode root){
        int min = root.val;
        while(root.left != null){
            root = root.left;
            min = root.val;
        }
        return min;
    }
}
