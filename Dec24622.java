import java.util.ArrayDeque;
import java.util.Deque;

public class Dec24622 {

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
        Dec24622 dec = new Dec24622();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(2);
        TreeNode node3 = dec.new TreeNode(3);
        node1.left = node2;
        node1.right = node3;
        TreeNode node7 = dec.new TreeNode(4);
        TreeNode node8 = dec.new TreeNode(5);
        node2.left = node7;
        node2.right = node8;
        TreeNode node4 = dec.new TreeNode(2);
        TreeNode node5 = dec.new TreeNode(4);
        TreeNode node6 = dec.new TreeNode(5);
        node4.left = node5;
        node4.right = node6;
        System.out.println("isSubtree--->" + dec.isSubtree(node1, node4));
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null)
            return true;
        if (root == null)
            return false;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        nodes.push(root);
        while (!nodes.isEmpty()) {
            TreeNode current = nodes.pop();
            if (sameTree(current, subRoot))
                return true;
            if (current.left != null)
                nodes.push(current.left);
            if (current.right != null)
                nodes.push(current.right);
        }
        return false;
    }

    public boolean sameTree(TreeNode current, TreeNode subRoot) {
        Deque<TreeNode[]> pairs = new ArrayDeque<>();
        pairs.push(new TreeNode[] { current, subRoot });
        while (!pairs.isEmpty()) {
            TreeNode[] pair = pairs.pop();
            TreeNode a = pair[0];
            TreeNode b = pair[1];
            if (a == null && b == null)
                continue;
            if (a == null || b == null || a.val != b.val)
                return false;

            pairs.push(new TreeNode[] { a.left, b.left });
            pairs.push(new TreeNode[] { a.right, b.right });
        }
        return true;
    }

}
