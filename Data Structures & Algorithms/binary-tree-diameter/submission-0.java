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
    public int diameterOfBinaryTree(TreeNode node) {
        if (node == null){
            return 0;
        }
        return Math.max(toLeaf(node.left) + toLeaf(node.right), Math.max(diameterOfBinaryTree(node.left),diameterOfBinaryTree(node.right)));
        // toLeaf(root.left) + 1 + toLeaf(node.right) -> Option 1.
        // Option 2: Diameter of node.left
        // Option 3: Diameter of node.right?
    }

    private int toLeaf(TreeNode node){
        if (node == null){
            return 0;
        }
        return 1 + Math.max(toLeaf(node.left),toLeaf(node.right));
    }

    
}
