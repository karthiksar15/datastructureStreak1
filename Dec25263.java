import java.util.Stack;

public class Dec25263 {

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
        Dec25263 dec = new Dec25263();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(2);
        TreeNode node3 = dec.new TreeNode(3);
        TreeNode node4 = dec.new TreeNode(5);
        TreeNode node5 = dec.new TreeNode(2);
        TreeNode node6 = dec.new TreeNode(2);
        TreeNode node7 = dec.new TreeNode(5);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;
        System.out.println("removeLeafNodes--->" + dec.removeLeafNodes(node1, 2).val);
    }

    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if (root == null)
            return null;
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root, visited = null;
        while (!stack.isEmpty() || cur != null) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.peek();
            if (cur.right != null && cur.right != visited) {
                cur = cur.right;
                continue;
            }
            stack.pop();
            if (cur.left == null && cur.right == null && cur.val == target) {
                if (stack.isEmpty())
                    return null;
                TreeNode parent = stack.peek();
                if (parent.left == cur) {
                    parent.left = null;
                } else if (parent.right == cur) {
                    parent.right = null;
                }
            } else {
                visited = cur;
            }
            cur = null;
        }
        return root;
    }

}
