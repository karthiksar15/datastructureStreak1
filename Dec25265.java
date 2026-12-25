import java.util.LinkedList;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class Dec25265 {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) {
        Dec25265 dec = new Dec25265();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(2);
        TreeNode node3 = dec.new TreeNode(3);
        TreeNode node4 = dec.new TreeNode(4);
        TreeNode node5 = dec.new TreeNode(5);
        node1.left = node2;
        node1.right = node3;
        node3.left = node4;
        node3.right = node5;

        System.out.println("maxPathSum--->" + dec.serialize(node1));
    }

    public String serialize(TreeNode root) {
        if (root == null)
            return "N";
        StringBuilder res = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) {
                res.append("N,");
            } else {
                res.append(node.val).append(",");
                q.add(node.left);
                q.add(node.right);
            }
        }
        return res.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] vals = data.split(",");
        if (vals[0].equals("N"))
            return null;
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int idx = 1;
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (!vals[idx].equals("N")) {
                node.left = new TreeNode(Integer.parseInt(vals[idx]));
                q.add(node.left);
            }
            idx++;
            if (!vals[idx].equals("N")) {
                node.right = new TreeNode(Integer.parseInt(vals[idx]));
                q.add(node.right);
            }
            idx++;
        }
        return root;
    }

}
