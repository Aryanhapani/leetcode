/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        if(original==null){
            return null;
        }

         Queue<TreeNode> queue1 = new LinkedList<>();
         Queue<TreeNode> queue2 = new LinkedList<>();

       queue1.add(original);        
       queue2.add(cloned);

       while(!queue1.isEmpty()){
        TreeNode node1=queue1.poll();
        TreeNode node2=queue2.poll();
        if(node1 == target){
            return node2;
        }
        if(node1.left!=null){
            queue1.add(node1.left);
            queue2.add(node2.left);
        }

        if(node2.right!=null){
            queue1.add(node1.right);
            queue2.add(node2.right);
        }

       }        
        return null;
    }
}