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
    class pair{
        TreeNode first;
        TreeNode second;

        pair(TreeNode first,TreeNode second){
            this.first=first;
            this.second=second;
        }


    }

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if(root1==null){
            return root2;
        }
        if (root2==null) {
            return root1;
        }

        Queue<pair> queue=new LinkedList<>();
    
        root1.val+=root2.val;

        queue.add(new pair(root1, root2));

        while (!queue.isEmpty()) {
            pair temp=queue.poll();

            TreeNode first=temp.first;
            TreeNode second=temp.second;

            //for left child
            if (first.left != null && second.left != null) {
                first.left.val+=second.left.val;
                queue.add(new pair(first.left, second.left));
            }

            
            
            if (first.left == null && second.left != null) {
                first.left=copytree(second.left);
            }

           //for right child
            if (first.right != null && second.right != null) {
                first.right.val+=second.right.val;
                queue.add(new pair(first.right, second.right));

            }

           
            if (first.right == null && second.right != null) {
                first.right=copytree(second.right);
            }

        }

        return root1;
        
    }

     public TreeNode copytree(TreeNode root){
          if (root==null) {
            return null;
          }

          TreeNode newnode=new TreeNode(root.val);

          newnode.left=copytree(root.left);
          newnode.right=copytree(root.right);

          return newnode;
        }
}