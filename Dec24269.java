import java.util.Deque;
import java.util.LinkedList;

public class Dec24269 {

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
        Dec24269 dec = new Dec24269();
        TreeNode node1 = dec.new TreeNode(2);
        TreeNode node2 = dec.new TreeNode(1);
        TreeNode node3 = dec.new TreeNode(3);
        node1.left = node2;
        node1.right = node3;
        System.out.println("goodNodes--->" + dec.isValidBST(node1));
    }

    record BoundNode(TreeNode node, long low, long high) {
    }

    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }

        Deque<BoundNode> q = new LinkedList<>();
        q.offer(new BoundNode(root, Long.MIN_VALUE, Long.MAX_VALUE));

        while (!q.isEmpty()) {
            BoundNode current = q.poll();
            TreeNode node = current.node();

            if (node.val <= current.low() || node.val >= current.high()) {
                return false;
            }

            if (node.left != null) {
                q.offer(new BoundNode(node.left, current.low(), node.val));
            }
            if (node.right != null) {
                q.offer(new BoundNode(node.right, node.val, current.high()));
            }
        }

        return true;
    }

}
